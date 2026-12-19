package com.josebieco.dirtcheapgolems.platform.neoforge;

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
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.common.CommonHooks;
import net.neoforged.neoforge.event.EventHooks;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.transfer.ResourceHandlerUtil;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.transaction.Transaction;
import org.jspecify.annotations.Nullable;

import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

public final class NeoForgePlatform implements Platform {
    private static final Map<ResourceKey<?>, DeferredRegister<?>> REGISTERS = new LinkedHashMap<>();

    /** Hooks every DeferredRegister created by {@link #register} to the mod bus; call after {@link DirtCheapGolems#init()}. */
    static void registerAll(IEventBus modBus) {
        REGISTERS.values().forEach(r -> r.register(modBus));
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
        var handler = level.getCapability(Capabilities.Item.BLOCK, pos, null);
        if (handler == null) return null;
        return (stack, simulate) -> {
            if (stack.isEmpty()) return ItemStack.EMPTY;
            try (var transaction = Transaction.openRoot()) {
                int inserted = ResourceHandlerUtil.insertStacking(handler, ItemResource.of(stack), stack.getCount(), transaction);
                if (!simulate) transaction.commit();
                return stack.copyWithCount(stack.getCount() - inserted);
            }
        };
    }

    @Override
    public boolean canMobGrief(ServerLevel level, Entity entity) {
        return EventHooks.canEntityGrief(level, entity);
    }

    @Override
    public boolean fireLivingDeath(LivingEntity entity, DamageSource source) {
        return CommonHooks.onLivingDeath(entity, source);
    }
}
