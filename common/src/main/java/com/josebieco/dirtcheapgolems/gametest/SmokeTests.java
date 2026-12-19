package com.josebieco.dirtcheapgolems.gametest;

import net.minecraft.gametest.framework.GameTestHelper;

@GameTestPrefix("smoke")
public final class SmokeTests {
    @GameTest(structure = Arena.STRUCTURE)
    public static void arenaLoads(GameTestHelper helper) {
        helper.succeed();
    }
}
