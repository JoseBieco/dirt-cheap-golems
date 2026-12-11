package com.josebieco.dirtcheapgolems.entity;

import com.josebieco.dirtcheapgolems.config.GolemConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;

/** "Congelador" (spec 2.2): slows hostile mobs around it and freezes still water underfoot; melts in the heat. */
public class IceGolem extends AbstractCheapGolem {
    /** Biomes at or above this base temperature melt the golem (desert, savanna, badlands, the Nether). */
    private static final float HOT_BIOME_TEMPERATURE = 1.0F;

    private int pulseTicks;

    public IceGolem(EntityType<? extends IceGolem> type, Level level) {
        super(type, level);
    }

    @Override
    protected void environmentTick() {
        if (this.onGround()) freezeWaterUnderfoot();
        if (++pulseTicks < 20) return;
        pulseTicks = 0;

        if (this.isOnFire() || this.isInLava())
            consumeIntegrity(GolemConfig.iceFireDecayPerSecond());
        else if (isInHotBiome())
            consumeIntegrity(GolemConfig.iceHeatDecayPerSecond());
        if (this.isRemoved()) return;

        boolean slowedAny = false;
        for (var mob : hostilesWithin(GolemConfig.iceAuraRange())) {
            mob.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, GolemConfig.iceSlownessTicks(), 1), this);
            slowedAny = true;
        }
        if (slowedAny) consumeIntegrity(GolemConfig.icePulseCost());
    }

    public boolean isInHotBiome() {
        return this.level().getBiome(this.blockPosition()).value().getBaseTemperature() >= HOT_BIOME_TEMPERATURE;
    }

    /** Frost Walker for golems: still water sources just below the golem turn into frosted ice, which melts back. */
    private void freezeWaterUnderfoot() {
        int radius = GolemConfig.iceFreezeRadius();
        if (radius <= 0 || !(this.level() instanceof ServerLevel level)) return;
        var below = this.blockPosition().below();
        var frosted = Blocks.FROSTED_ICE.defaultBlockState();
        for (var pos : BlockPos.betweenClosed(below.offset(-radius, 0, -radius), below.offset(radius, 0, radius))) {
            if (!pos.closerThan(below, radius + 0.5)) continue;
            if (!level.getBlockState(pos.above()).isAir()) continue;
            var fluid = level.getFluidState(pos);
            if (fluid.getType() != Fluids.WATER || !fluid.isSource() || !level.getBlockState(pos).is(Blocks.WATER)) continue;
            level.setBlockAndUpdate(pos, frosted);
            level.scheduleTick(pos, Blocks.FROSTED_ICE, 60 + this.getRandom().nextInt(60));
        }
    }

    @Override
    protected BlockState getMaterialState() {
        return Blocks.SNOW_BLOCK.defaultBlockState();
    }

    @Override
    protected ItemStack getCrumbleDrop() {
        return new ItemStack(Items.SNOWBALL, 4);
    }

    @Override
    protected double getCrumbleDropChance() {
        return GolemConfig.iceDropChance();
    }
}
