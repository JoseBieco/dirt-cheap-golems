package com.josebieco.dirtcheapgolems.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A loader-independent config file with the same builder API and TOML layout as Forge's {@code ForgeConfigSpec},
 * so a file written by earlier Forge-only versions keeps its values.
 * Supports only what this mod uses: one level of {@code [section]}, int, double and boolean values.
 * shortcut: read once at startup (no hot reload, no client sync); add a file watcher if live edits are wanted.
 */
public final class ConfigSpec {
    private static final Logger LOGGER = LoggerFactory.getLogger(ConfigSpec.class);

    private final List<Value<?>> values;

    private ConfigSpec(List<Value<?>> values) {
        this.values = List.copyOf(values);
    }

    /** Reads {@code file}; a missing file, missing key or invalid value is (re)written with its default. */
    public void load(Path file) {
        Map<String, String> raw = new HashMap<>();
        boolean exists = Files.exists(file);
        if (exists) {
            try {
                raw = parse(Files.readAllLines(file, StandardCharsets.UTF_8));
            } catch (IOException e) {
                throw new UncheckedIOException("Could not read config " + file, e);
            }
        }
        boolean rewrite = !exists;
        for (var value : values) {
            String text = raw.get(value.path());
            if (text == null || !value.set(text)) {
                if (text != null) LOGGER.warn("Config {}: invalid {} = {}, using default {}", file, value.path(), text, value.defaultValue);
                value.reset();
                rewrite = true;
            }
        }
        if (rewrite) {
            try {
                Files.createDirectories(file.getParent());
                Files.writeString(file, write(), StandardCharsets.UTF_8);
            } catch (IOException e) {
                LOGGER.error("Could not write config {}", file, e);
            }
        }
    }

    /** {@code section.key -> raw value} of a TOML file with one level of sections. */
    static Map<String, String> parse(List<String> lines) {
        Map<String, String> result = new HashMap<>();
        String section = "";
        for (String line : lines) {
            line = line.strip();
            if (line.isEmpty() || line.startsWith("#")) continue;
            if (line.startsWith("[") && line.endsWith("]")) {
                section = line.substring(1, line.length() - 1).strip();
                continue;
            }
            int eq = line.indexOf('=');
            if (eq < 0) continue;
            String value = line.substring(eq + 1);
            int comment = value.indexOf('#');
            if (comment >= 0) value = value.substring(0, comment);
            result.put(section + "." + line.substring(0, eq).strip(), value.strip());
        }
        return result;
    }

    String write() {
        var out = new StringBuilder();
        String section = null;
        for (var value : values) {
            if (!value.section.equals(section)) {
                if (section != null) out.append('\n');
                section = value.section;
                out.append('[').append(section).append("]\n");
            }
            if (value.comment != null) out.append("\t#").append(value.comment).append('\n');
            if (value.range() != null) out.append("\t#Range: ").append(value.range()).append('\n');
            out.append('\t').append(value.key).append(" = ").append(value.value).append('\n');
        }
        return out.toString();
    }

    public static final class Builder {
        private final List<Value<?>> values = new ArrayList<>();
        private String section = "";
        private String comment;

        public Builder push(String section) {
            this.section = section;
            return this;
        }

        public Builder pop() {
            this.section = "";
            return this;
        }

        public Builder comment(String comment) {
            this.comment = comment;
            return this;
        }

        public IntValue defineInRange(String key, int defaultValue, int min, int max) {
            return add(new IntValue(section, key, takeComment(), defaultValue, min, max));
        }

        public DoubleValue defineInRange(String key, double defaultValue, double min, double max) {
            return add(new DoubleValue(section, key, takeComment(), defaultValue, min, max));
        }

        public BooleanValue define(String key, boolean defaultValue) {
            return add(new BooleanValue(section, key, takeComment(), defaultValue));
        }

        public ConfigSpec build() {
            return new ConfigSpec(values);
        }

        private String takeComment() {
            String c = comment;
            comment = null;
            return c;
        }

        private <V extends Value<?>> V add(V value) {
            values.add(value);
            return value;
        }
    }

    public abstract static sealed class Value<T> permits IntValue, DoubleValue, BooleanValue {
        final String section;
        final String key;
        final String comment;
        final T defaultValue;
        T value;

        Value(String section, String key, String comment, T defaultValue) {
            this.section = section;
            this.key = key;
            this.comment = comment;
            this.defaultValue = defaultValue;
            this.value = defaultValue;
        }

        public T get() {
            return value;
        }

        void reset() {
            value = defaultValue;
        }

        String path() {
            return section + "." + key;
        }

        String range() {
            return null;
        }

        /** Parses and stores {@code text}; {@code false} if it is malformed or out of range. */
        abstract boolean set(String text);
    }

    public static final class IntValue extends Value<Integer> {
        private final int min;
        private final int max;

        IntValue(String section, String key, String comment, int defaultValue, int min, int max) {
            super(section, key, comment, defaultValue);
            this.min = min;
            this.max = max;
        }

        @Override
        String range() {
            return min + " ~ " + max;
        }

        @Override
        boolean set(String text) {
            try {
                int v = Integer.parseInt(text);
                if (v < min || v > max) return false;
                value = v;
                return true;
            } catch (NumberFormatException e) {
                return false;
            }
        }
    }

    public static final class DoubleValue extends Value<Double> {
        private final double min;
        private final double max;

        DoubleValue(String section, String key, String comment, double defaultValue, double min, double max) {
            super(section, key, comment, defaultValue);
            this.min = min;
            this.max = max;
        }

        @Override
        String range() {
            return min + " ~ " + max;
        }

        @Override
        boolean set(String text) {
            try {
                double v = Double.parseDouble(text);
                if (!(v >= min && v <= max)) return false;   // also rejects NaN
                value = v;
                return true;
            } catch (NumberFormatException e) {
                return false;
            }
        }
    }

    public static final class BooleanValue extends Value<Boolean> {
        BooleanValue(String section, String key, String comment, boolean defaultValue) {
            super(section, key, comment, defaultValue);
        }

        @Override
        boolean set(String text) {
            if (!text.equals("true") && !text.equals("false")) return false;
            value = Boolean.parseBoolean(text);
            return true;
        }
    }
}
