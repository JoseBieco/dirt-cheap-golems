package com.josebieco.dirtcheapgolems.entity;

import com.josebieco.dirtcheapgolems.config.GolemConfig;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** "Vigia" (spec 2.2): a stationary lookout that makes nearby hostile mobs glow; wears out in sunlight. */
public class SoulSandGolem extends AbstractCheapGolem {
    private int sunTicks;
    private int watchTicks;

    public SoulSandGolem(EntityType<? extends SoulSandGolem> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return createBaseAttributes()
            .add(Attributes.MOVEMENT_SPEED, 0.0)
            .add(Attributes.KNOCKBACK_RESISTANCE, 1.0);
    }

    @Override
    protected void registerGoals() {
        // Stationary like the Sand Golem: no movement goals.
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    protected void environmentTick() {
        if (++sunTicks >= 20) {
            sunTicks = 0;
            if (isInSunlight()) consumeIntegrity(GolemConfig.soulSandSunDecayPerSecond());
            if (this.isRemoved()) return;
        }
        if (++watchTicks < GolemConfig.soulSandWatchInterval()) return;
        watchTicks = 0;
        boolean revealedAny = false;
        for (var mob : hostilesWithin(GolemConfig.soulSandWatchRange())) {
            mob.addEffect(new MobEffectInstance(MobEffects.GLOWING, GolemConfig.soulSandGlowingTicks(), 0), this);
            revealedAny = true;
        }
        if (revealedAny) {
            if (this.level() instanceof ServerLevel level)
                level.sendParticles(ParticleTypes.SOUL, this.getX(), this.getY(1.0), this.getZ(), 4, 0.2, 0.2, 0.2, 0.02);
            consumeIntegrity(GolemConfig.soulSandPulseCost());
        }
    }

    /** Same rule as undead burning: daytime and open sky above the head. */
    public boolean isInSunlight() {
        return this.level().isBrightOutside() && this.level().canSeeSky(this.blockPosition().above());
    }

    @Override
    protected BlockState getMaterialState() {
        return Blocks.SOUL_SAND.defaultBlockState();
    }

    @Override
    protected ItemStack getCrumbleDrop() {
        return new ItemStack(Items.SOUL_SAND);
    }

    @Override
    protected double getCrumbleDropChance() {
        return GolemConfig.soulSandDropChance();
    }
}
