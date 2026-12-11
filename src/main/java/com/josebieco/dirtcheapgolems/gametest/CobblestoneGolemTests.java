package com.josebieco.dirtcheapgolems.gametest;

import com.josebieco.dirtcheapgolems.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.EntityTypes;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import net.minecraftforge.gametest.GameTestPrefix;

@GameTestNamespace("dirtcheapgolems")
@GameTestPrefix("cobblestone")
public final class CobblestoneGolemTests {
    @GameTest(structure = Arena.STRUCTURE, maxTicks = 60)
    public static void tauntsNearbyZombie(GameTestHelper helper) {
        Arena.floor(helper);
        var zombie = helper.spawnWithNoFreeWill(EntityTypes.ZOMBIE, new BlockPos(7, 1, 4));
        var golem = helper.spawn(ModEntities.COBBLESTONE_GOLEM.get(), new BlockPos(2, 1, 4));
        helper.succeedWhen(() -> {
            helper.assertTrue(zombie.getTarget() == golem, "zombie should target the cobblestone golem");
            helper.assertTrue(golem.getIntegrity() <= 99, "a taunt costs integrity");
        });
    }

    @GameTest(structure = Arena.STRUCTURE, maxTicks = 60)
    public static void ignoresVillagers(GameTestHelper helper) {
        Arena.floor(helper);
        var villager = helper.spawnWithNoFreeWill(EntityTypes.VILLAGER, new BlockPos(7, 1, 4));
        var golem = helper.spawn(ModEntities.COBBLESTONE_GOLEM.get(), new BlockPos(2, 1, 4));
        helper.runAfterDelay(45, () -> {
            helper.assertTrue(villager.isAlive(), "villager untouched");
            helper.assertTrue(golem.getIntegrity() >= 99, "no taunt cost without hostiles");
            helper.succeed();
        });
    }
}
