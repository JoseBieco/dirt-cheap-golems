package com.josebieco.dirtcheapgolems.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ConfigSpecTest {
    private record Spec(ConfigSpec spec, ConfigSpec.IntValue ticks, ConfigSpec.DoubleValue chance, ConfigSpec.BooleanValue flag) {}

    private static Spec spec() {
        var b = new ConfigSpec.Builder();
        b.push("general");
        var ticks = b.comment("Ticks").defineInRange("ticks", 600, 20, 72000);
        b.pop();
        b.push("dirt");
        var chance = b.comment("Chance").defineInRange("dropChance", 0.5, 0.0, 1.0);
        var flag = b.define("flag", false);
        b.pop();
        return new Spec(b.build(), ticks, chance, flag);
    }

    @Test
    void missingFileIsWrittenWithDefaults(@TempDir Path dir) throws Exception {
        var s = spec();
        var file = dir.resolve("sub/test.toml");
        s.spec().load(file);
        assertEquals(600, s.ticks().get());
        String text = Files.readString(file);
        assertTrue(text.contains("[general]\n\t#Ticks\n\t#Range: 20 ~ 72000\n\tticks = 600\n"), text);
        assertTrue(text.contains("\tflag = false\n"), text);
    }

    @Test
    void readsForgeWrittenFile(@TempDir Path dir) throws Exception {
        var file = dir.resolve("test.toml");
        Files.writeString(file, "[general]\r\n\t#Ticks\r\n\t#Range: 20 ~ 72000\r\n\tticks = 1200\r\n\r\n[dirt]\r\n\tdropChance = 0.25 # note\r\n\tflag = true\r\n");
        var s = spec();
        s.spec().load(file);
        assertEquals(1200, s.ticks().get());
        assertEquals(0.25, s.chance().get());
        assertEquals(true, s.flag().get());
        assertTrue(Files.readString(file).contains("ticks = 1200"), "complete file must be left as is");
    }

    @Test
    void invalidOrOutOfRangeFallsBackToDefaultAndRewrites(@TempDir Path dir) throws Exception {
        var file = dir.resolve("test.toml");
        Files.writeString(file, "[general]\nticks = 5\n[dirt]\ndropChance = abc\n");
        var s = spec();
        s.spec().load(file);
        assertEquals(600, s.ticks().get());
        assertEquals(0.5, s.chance().get());
        String text = Files.readString(file);
        assertTrue(text.contains("ticks = 600") && text.contains("dropChance = 0.5") && text.contains("flag = false"), text);
    }
}
