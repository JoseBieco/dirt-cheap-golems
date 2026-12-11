package com.josebieco.dirtcheapgolems.entity;

import com.josebieco.dirtcheapgolems.config.GolemConfig;
import com.josebieco.dirtcheapgolems.entity.ai.BonemealPlantsGoal;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** "Jardineiro" (spec 2.2): uses bone meal on growing plants around home; dries out where it never rains. */
public class MossGolem extends AbstractCheapGolem {
    private int environmentTicks;

    public MossGolem(EntityType<? extends MossGolem> type, Level level) {
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(3, new BonemealPlantsGoal(this, 1.0));
    }

    /** Dries out (dryDecayPerSecond) in the Nether and in biomes without rain, checked once per second. */
    @Override
    protected void environmentTick() {
        if (++environmentTicks < 20) return;
        environmentTicks = 0;
        if (isInDryPlace()) consumeIntegrity(GolemConfig.mossDryDecayPerSecond());
    }

    public boolean isInDryPlace() {
        return this.level().dimension() == Level.NETHER
            || !this.level().getBiome(this.blockPosition()).value().hasPrecipitation();
    }

    @Override
    protected BlockState getMaterialState() {
        return Blocks.MOSS_BLOCK.defaultBlockState();
    }

    @Override
    protected ItemStack getCrumbleDrop() {
        return new ItemStack(Items.MOSS_BLOCK);
    }

    @Override
    protected double getCrumbleDropChance() {
        return GolemConfig.mossDropChance();
    }
}
