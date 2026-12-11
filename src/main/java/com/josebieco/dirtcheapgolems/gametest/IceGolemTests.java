package com.josebieco.dirtcheapgolems.gametest;

import com.josebieco.dirtcheapgolems.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import net.minecraftforge.gametest.GameTestPrefix;

@GameTestNamespace("dirtcheapgolems")
@GameTestPrefix("ice")
public final class IceGolemTests {
    @GameTest(structure = Arena.STRUCTURE, maxTicks = 60)
    public static void slowsNearbyZombie(GameTestHelper helper) {
        Arena.floor(helper);
        Arena.rainyBiome(helper);
        var zombie = helper.spawnWithNoFreeWill(EntityTypes.ZOMBIE, new BlockPos(6, 1, 4));
        var golem = helper.spawn(ModEntities.ICE_GOLEM.get(), new BlockPos(3, 1, 4));
        helper.succeedWhen(() -> {
            helper.assertLivingEntityHasMobEffect(zombie, MobEffects.SLOWNESS, 1);
            helper.assertTrue(golem.getIntegrity() <= 99, "a pulse costs integrity");
        });
    }

    @GameTest(structure = Arena.STRUCTURE, maxTicks = 40)
    public static void freezesWaterUnderfoot(GameTestHelper helper) {
        Arena.floor(helper);
        var water = new BlockPos(5, 0, 4);
        helper.setBlock(water, Blocks.WATER);
        helper.spawn(ModEntities.ICE_GOLEM.get(), new BlockPos(4, 1, 4));
        helper.succeedWhen(() -> helper.assertBlockPresent(Blocks.FROSTED_ICE, water));
    }

    @GameTest(structure = Arena.STRUCTURE, maxTicks = 60)
    public static void meltsInDesert(GameTestHelper helper) {
        Arena.floor(helper);
        Arena.biome(helper, "minecraft:desert");
        var golem = helper.spawn(ModEntities.ICE_GOLEM.get(), new BlockPos(4, 1, 4));
        helper.runAfterDelay(45, () -> {
            helper.assertTrue(golem.isInHotBiome(), "desert is hot");
            helper.assertTrue(golem.getIntegrity() <= 98, () -> "expected melting, integrity " + golem.getIntegrity());
            helper.succeed();
        });
    }
}
