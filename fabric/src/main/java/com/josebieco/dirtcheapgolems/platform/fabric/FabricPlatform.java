package com.josebieco.dirtcheapgolems.platform.fabric;

import com.josebieco.dirtcheapgolems.DirtCheapGolems;
import com.josebieco.dirtcheapgolems.platform.Platform;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gamerules.GameRules;
import org.jspecify.annotations.Nullable;

import java.nio.file.Path;
import java.util.function.Supplier;

public final class FabricPlatform implements Platform {
    @Override
    public <R, T extends R> Supplier<T> register(Registry<R> registry, String name, Supplier<T> factory) {
        T value = Registry.register(registry, DirtCheapGolems.id(name), factory.get());
        return () -> value;
    }

    @Override
    public Path configDir() {
        return FabricLoader.getInstance().getConfigDir();
    }

    @Override
    public @Nullable ItemStorage itemStorage(Level level, BlockPos pos) {
        // Fully qualified: Platform.ItemStorage shadows the import inside this class.
        var storage = net.fabricmc.fabric.api.transfer.v1.item.ItemStorage.SIDED.find(level, pos, null);
        if (storage == null) return null;
        return (stack, simulate) -> {
            if (stack.isEmpty()) return ItemStack.EMPTY;
            try (var transaction = Transaction.openOuter()) {
                long inserted = storage.insert(ItemVariant.of(stack), stack.getCount(), transaction);
                if (!simulate) transaction.commit();
                return stack.copyWithCount(stack.getCount() - (int) inserted);
            }
        };
    }

    @Override
    public boolean canMobGrief(ServerLevel level, Entity entity) {
        return level.getGameRules().get(GameRules.MOB_GRIEFING);
    }

    @Override
    public boolean fireLivingDeath(LivingEntity entity, DamageSource source) {
        return false;   // Fabric has no cancellable event at this point (ALLOW_DEATH already ran in hurt)
    }
}
