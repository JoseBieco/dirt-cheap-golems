package com.josebieco.dirtcheapgolems.entity;

import com.josebieco.dirtcheapgolems.config.GolemConfig;
import com.josebieco.dirtcheapgolems.registry.ModTags;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** "Provocador" (spec 2.2): a slow tank that pulls the aggro of nearby hostile mobs onto itself. Never attacks. */
public class CobblestoneGolem extends AbstractCheapGolem {
    private int tauntTicks;

    public CobblestoneGolem(EntityType<? extends CobblestoneGolem> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return createBaseAttributes()
            .add(Attributes.MAX_HEALTH, 40.0)
            .add(Attributes.ARMOR, 6.0)
            .add(Attributes.KNOCKBACK_RESISTANCE, 0.8)
            .add(Attributes.MOVEMENT_SPEED, 0.15);
    }

    /** Once per second: hostiles in range that target anything else switch to this golem (tauntCost each). */
    @Override
    protected void environmentTick() {
        if (++tauntTicks < 20) return;
        tauntTicks = 0;
        for (var mob : hostilesWithin(GolemConfig.cobblestoneTauntRange())) {
            if (mob.getTarget() == this || mob.is(ModTags.EntityTypes.BOSSES)) continue;
            mob.setTarget(this);
            consumeIntegrity(GolemConfig.cobblestoneTauntCost());
            if (this.isRemoved()) return;
        }
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float damage) {
        boolean hurt = super.hurtServer(level, source, damage);
        if (hurt && source.getEntity() instanceof LivingEntity && !source.is(DamageTypeTags.IS_PROJECTILE))
            consumeIntegrity(GolemConfig.cobblestoneMeleeHitCost());
        return hurt;
    }

    @Override
    protected BlockState getMaterialState() {
        return Blocks.COBBLESTONE.defaultBlockState();
    }

    @Override
    protected ItemStack getCrumbleDrop() {
        return new ItemStack(Items.COBBLESTONE);
    }

    @Override
    protected double getCrumbleDropChance() {
        return GolemConfig.cobblestoneDropChance();
    }
}
