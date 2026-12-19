package com.josebieco.dirtcheapgolems.platform.neoforge;

import com.josebieco.dirtcheapgolems.DirtCheapGolems;
import com.josebieco.dirtcheapgolems.registry.ModEntities;
import com.josebieco.dirtcheapgolems.registry.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

@Mod(DirtCheapGolems.MOD_ID)
public final class DirtCheapGolemsNeoForge {
    public DirtCheapGolemsNeoForge(IEventBus modBus) {
        DirtCheapGolems.init();
        NeoForgePlatform.registerAll(modBus);
        modBus.addListener((EntityAttributeCreationEvent event) -> ModEntities.createAttributes(event::put));
        modBus.addListener((BuildCreativeModeTabContentsEvent event) -> ModItems.addCreative(event.getTabKey(), event::accept));
    }
}
