package com.josebieco.dirtcheapgolems.platform;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

import java.nio.file.Path;
import java.util.function.Supplier;

/** The few things the common code needs from the mod loader. One implementation per loader, found by {@link Services}. */
public interface Platform {
    /** Registers {@code factory}'s value under this mod's namespace; the supplier is valid once the registry event ran. */
    <R, T extends R> Supplier<T> register(Registry<R> registry, String name, Supplier<T> factory);

    Path configDir();

    /** The item inventory of the block at {@code pos} (double chests combined), or {@code null} if it has none. */
    @Nullable ItemStorage itemStorage(Level level, BlockPos pos);

    /** Whether {@code entity} may change blocks (mob griefing game rule, or the loader's event). */
    boolean canMobGrief(ServerLevel level, Entity entity);

    /** Fires the loader's living-death event; {@code true} means a listener cancelled the death. */
    boolean fireLivingDeath(LivingEntity entity, DamageSource source);

    @FunctionalInterface
    interface ItemStorage {
        /** Inserts as much of {@code stack} as fits; returns what is left. {@code stack} is never modified. */
        ItemStack insert(ItemStack stack, boolean simulate);
    }
}
