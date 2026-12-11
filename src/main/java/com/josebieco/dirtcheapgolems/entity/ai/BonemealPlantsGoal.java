package com.josebieco.dirtcheapgolems.entity.ai;

import com.josebieco.dirtcheapgolems.config.GolemConfig;
import com.josebieco.dirtcheapgolems.entity.AbstractCheapGolem;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.item.BoneMealItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BonemealSource;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.CocoaBlock;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.StemBlock;
import net.minecraft.world.level.block.SweetBerryBushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

import java.util.EnumSet;

/** Moss golem job (spec 2.2): walk to the nearest growing plant around home and use bone meal on it. */
public class BonemealPlantsGoal extends Goal {
    private static final double REACH = 1.5;
    private static final int GIVE_UP_TICKS = 200;

    private final AbstractCheapGolem golem;
    private final double speed;
    private int scanCooldown;
    private @Nullable BlockPos target;
    private int ticksRunning;

    public BonemealPlantsGoal(AbstractCheapGolem golem, double speed) {
        this.golem = golem;
        this.speed = speed;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        if (--scanCooldown > 0) return false;
        scanCooldown = GolemConfig.mossBonemealInterval();
        target = findNearestPlant();
        return target != null;
    }

    @Override
    public boolean canContinueToUse() {
        return target != null && ticksRunning < GIVE_UP_TICKS && isGrowingPlant(golem.level(), target);
    }

    @Override
    public void start() {
        ticksRunning = 0;
        moveToTarget();
    }

    @Override
    public void stop() {
        target = null;
        golem.getNavigation().stop();
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        if (target == null) return;
        ticksRunning++;
        golem.getLookControl().setLookAt(Vec3.atCenterOf(target));
        if (golem.position().closerThan(Vec3.atBottomCenterOf(target), REACH)) {
            fertilize(target);
            target = null;
        } else if (ticksRunning % 20 == 0 || golem.getNavigation().isDone()) {
            moveToTarget();
        }
    }

    private void moveToTarget() {
        if (target != null)
            golem.getNavigation().moveTo(target.getX() + 0.5, target.getY(), target.getZ() + 0.5, speed);
    }

    private @Nullable BlockPos findNearestPlant() {
        var level = golem.level();
        var origin = golem.blockPosition();
        var home = golem.getHomePos();
        int radius = GolemConfig.mossScanRadius();
        long homeRadiusSqr = (long) golem.effectiveHomeRadius() * golem.effectiveHomeRadius();
        BlockPos best = null;
        double bestDist = Double.MAX_VALUE;
        for (var pos : BlockPos.betweenClosed(origin.offset(-radius, -2, -radius), origin.offset(radius, 2, radius))) {
            if (home != null && home.distSqr(pos) > homeRadiusSqr) continue;
            double dist = origin.distSqr(pos);
            if (dist > (double) radius * radius || dist >= bestDist) continue;
            if (!isGrowingPlant(level, pos)) continue;
            best = pos.immutable();
            bestDist = dist;
        }
        return best;
    }

    /** Only farm plants: grass and flowers are bonemealable too, but would carpet the base in flowers. */
    private static boolean isGrowingPlant(Level level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        var block = state.getBlock();
        boolean farmPlant = block instanceof CropBlock || block instanceof SaplingBlock || block instanceof StemBlock
            || block instanceof SweetBerryBushBlock || block instanceof CocoaBlock;
        return farmPlant && block instanceof BonemealableBlock plant
            && plant.isValidBonemealTarget(level, pos, state, BonemealSource.INTERACTION);
    }

    private void fertilize(BlockPos pos) {
        if (!(golem.level() instanceof ServerLevel level)) return;
        // Revalidate: the plant may have grown or been harvested meanwhile. No cost then.
        if (!isGrowingPlant(level, pos)) return;
        if (BoneMealItem.applyBonemeal(new ItemStack(Items.BONE_MEAL), level, pos, null)) {
            level.levelEvent(1505, pos, 15); // bone meal particles, as when a player uses it
            golem.consumeIntegrity(GolemConfig.mossBonemealCost());
        }
    }
}
