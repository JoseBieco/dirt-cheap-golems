package com.josebieco.dirtcheapgolems.platform.forge;

import com.josebieco.dirtcheapgolems.DirtCheapGolems;
import com.josebieco.dirtcheapgolems.datagen.DataGenerators;
import com.josebieco.dirtcheapgolems.registry.ModEntities;
import com.josebieco.dirtcheapgolems.registry.ModItems;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(DirtCheapGolems.MOD_ID)
public final class DirtCheapGolemsForge {
    public DirtCheapGolemsForge(FMLJavaModLoadingContext context) {
        var modBusGroup = context.getModBusGroup();

        DirtCheapGolems.init();
        ForgePlatform.registerAll(modBusGroup);
        EntityAttributeCreationEvent.BUS.addListener(event -> ModEntities.createAttributes(event::put));
        BuildCreativeModeTabContentsEvent.BUS.addListener(event -> ModItems.addCreative(event.getTabKey(), event::accept));
        GatherDataEvent.getBus(modBusGroup).addListener(DataGenerators::gatherData);
    }
}
