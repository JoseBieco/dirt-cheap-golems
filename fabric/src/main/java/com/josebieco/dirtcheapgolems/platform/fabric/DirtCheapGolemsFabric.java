package com.josebieco.dirtcheapgolems.platform.fabric;

import com.josebieco.dirtcheapgolems.DirtCheapGolems;
import com.josebieco.dirtcheapgolems.registry.ModEntities;
import com.josebieco.dirtcheapgolems.registry.ModItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.registries.BuiltInRegistries;

public final class DirtCheapGolemsFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        DirtCheapGolems.init();
        ModEntities.createAttributes(FabricDefaultAttributeRegistry::register);
        CreativeModeTabEvents.MODIFY_OUTPUT_ALL.register((tab, output) ->
            BuiltInRegistries.CREATIVE_MODE_TAB.getResourceKey(tab).ifPresent(key -> ModItems.addCreative(key, output::accept)));
    }
}
