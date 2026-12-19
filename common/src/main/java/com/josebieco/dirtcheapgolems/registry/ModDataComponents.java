package com.josebieco.dirtcheapgolems.registry;

import com.josebieco.dirtcheapgolems.platform.Services;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;

import java.util.function.Supplier;

public final class ModDataComponents {

    /** Container linked to a Golem Core (spec v2 §3.1). */
    public static final Supplier<DataComponentType<GlobalPos>> LINKED_CONTAINER = Services.PLATFORM.register(BuiltInRegistries.DATA_COMPONENT_TYPE, "linked_container",
        () -> DataComponentType.<GlobalPos>builder()
            .persistent(GlobalPos.CODEC)
            .networkSynchronized(GlobalPos.STREAM_CODEC)
            .build());

    private ModDataComponents() {}

    /** Loads the class, which registers the entries. */
    public static void init() {}
}
