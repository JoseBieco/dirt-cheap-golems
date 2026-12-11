package com.josebieco.dirtcheapgolems.gametest;

import com.josebieco.dirtcheapgolems.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityTypes;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import net.minecraftforge.gametest.GameTestPrefix;

@GameTestNamespace("dirtcheapgolems")
@GameTestPrefix("soul_sand")
public final class SoulSandGolemTests {
    @GameTest(structure = Arena.STRUCTURE, maxTicks = 80)
    public static void revealsNearbyZombie(GameTestHelper helper) {
        Arena.floor(helper);
        var zombie = helper.spawnWithNoFreeWill(EntityTypes.ZOMBIE, new BlockPos(8, 1, 8));
        helper.spawn(ModEntities.SOUL_SAND_GOLEM.get(), new BlockPos(0, 1, 0));
        helper.succeedWhen(() -> helper.assertLivingEntityHasMobEffect(zombie, MobEffects.GLOWING, 0));
    }

    @GameTest(structure = Arena.STRUCTURE, maxTicks = 60)
    public static void doesNotMove(GameTestHelper helper) {
        Arena.floor(helper);
        var golem = helper.spawn(ModEntities.SOUL_SAND_GOLEM.get(), new BlockPos(4, 1, 4));
        helper.runAfterDelay(5, () -> {
            double x = golem.getX(), z = golem.getZ();
            helper.runAfterDelay(40, () -> {
                helper.assertTrue(Math.abs(golem.getX() - x) < 0.01 && Math.abs(golem.getZ() - z) < 0.01, "soul sand golem moved");
                helper.succeed();
            });
        });
    }
}
