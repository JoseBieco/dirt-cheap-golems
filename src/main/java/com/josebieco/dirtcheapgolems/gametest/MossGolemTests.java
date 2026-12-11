package com.josebieco.dirtcheapgolems.gametest;

import com.josebieco.dirtcheapgolems.entity.MossGolem;
import com.josebieco.dirtcheapgolems.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraftforge.gametest.GameTest;
import net.minecraftforge.gametest.GameTestNamespace;
import net.minecraftforge.gametest.GameTestPrefix;

@GameTestNamespace("dirtcheapgolems")
@GameTestPrefix("moss")
public final class MossGolemTests {
    static MossGolem golemAt(GameTestHelper helper, int x, int z) {
        var golem = helper.spawn(ModEntities.MOSS_GOLEM.get(), new BlockPos(x, 1, z));
        golem.setHomePos(helper.absolutePos(new BlockPos(x, 1, z)));
        return golem;
    }

    @GameTest(structure = Arena.STRUCTURE, maxTicks = 200)
    public static void bonemealsYoungCrop(GameTestHelper helper) {
        Arena.floor(helper);
        Arena.rainyBiome(helper);
        var farmland = new BlockPos(4, 1, 4);
        helper.setBlock(farmland, Blocks.FARMLAND);
        var crop = farmland.above();
        helper.setBlock(crop, ((CropBlock) Blocks.WHEAT).getStateForAge(0));
        var golem = golemAt(helper, 2, 4);
        helper.succeedWhen(() -> {
            var state = helper.getBlockState(crop);
            helper.assertTrue(state.getBlock() instanceof CropBlock c && c.getAge(state) > 0, "wheat should have grown");
            helper.assertTrue(golem.getIntegrity() <= 99, "bone meal costs integrity");
        });
    }

    @GameTest(structure = Arena.STRUCTURE, maxTicks = 60)
    public static void driesOutInDesert(GameTestHelper helper) {
        Arena.floor(helper);
        Arena.biome(helper, "minecraft:desert");
        var golem = golemAt(helper, 4, 4);
        helper.runAfterDelay(45, () -> {
            helper.assertTrue(golem.isInDryPlace(), "desert is dry");
            helper.assertTrue(golem.getIntegrity() <= 98, () -> "expected drying, integrity " + golem.getIntegrity());
            helper.succeed();
        });
    }
}
