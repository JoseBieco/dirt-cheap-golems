package com.josebieco.dirtcheapgolems.platform.forge;

import com.josebieco.dirtcheapgolems.DirtCheapGolems;
import com.josebieco.dirtcheapgolems.platform.Platform;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.fml.loading.FMLPaths;
import net.minecraftforge.registries.DeferredRegister;
import org.jspecify.annotations.Nullable;

import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

public final class ForgePlatform implements Platform {
    private static final Map<ResourceKey<?>, DeferredRegister<?>> REGISTERS = new LinkedHashMap<>();

    /** Hooks every DeferredRegister created by {@link #register} to the mod bus; call after {@link DirtCheapGolems#init()}. */
    static void registerAll(BusGroup modBusGroup) {
        REGISTERS.values().forEach(r -> r.register(modBusGroup));
    }

    @Override
    @SuppressWarnings("unchecked")
    public <R, T extends R> Supplier<T> register(Registry<R> registry, String name, Supplier<T> factory) {
        var deferred = (DeferredRegister<R>) REGISTERS.computeIfAbsent(registry.key(),
            key -> DeferredRegister.create(registry.key(), DirtCheapGolems.MOD_ID));
        return deferred.register(name, factory);
    }

    @Override
    public Path configDir() {
        return FMLPaths.CONFIGDIR.get();
    }

    @Override
    public @Nullable ItemStorage itemStorage(Level level, BlockPos pos) {
        var blockEntity = level.getBlockEntity(pos);
        if (blockEntity == null) return null;
        var handler = blockEntity.getCapability(ForgeCapabilities.ITEM_HANDLER).orElse(null);
        if (handler == null) return null;
        // Inserts into every slot (a double chest capability is already the combined inventory).
        return (stack, simulate) -> {
            ItemStack remaining = stack.copy();
            for (int slot = 0; slot < handler.getSlots() && !remaining.isEmpty(); slot++)
                remaining = handler.insertItem(slot, remaining, simulate);
            return remaining;
        };
    }

    @Override
    public boolean canMobGrief(ServerLevel level, Entity entity) {
        return ForgeEventFactory.getMobGriefingEvent(level, entity);
    }

    @Override
    public boolean fireLivingDeath(LivingEntity entity, DamageSource source) {
        return ForgeEventFactory.onLivingDeath(entity, source);
    }
}
