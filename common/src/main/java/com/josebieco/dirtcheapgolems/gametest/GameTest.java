package com.josebieco.dirtcheapgolems.gametest;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a {@code public static void name(GameTestHelper)} method as a game test (works on every loader).
 * Id: {@code dirtcheapgolems:<class @GameTestPrefix>/<method name in snake_case>}.
 * Only the fields this mod uses; the rest of the test instance takes vanilla's defaults (see {@link ModGameTests}).
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface GameTest {
    /** Structure id; without a namespace it is read as {@code dirtcheapgolems:<path>}. */
    String structure() default Arena.STRUCTURE;

    /** Test environment; "default" is {@code minecraft:default}, anything else {@code dirtcheapgolems:<name>}. */
    String environment() default "default";

    int maxTicks() default 100;

    boolean skyAccess() default false;
}
