package com.josebieco.dirtcheapgolems.platform.neoforge;

import com.josebieco.dirtcheapgolems.DirtCheapGolems;
import com.josebieco.dirtcheapgolems.client.ClientSetup;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = DirtCheapGolems.MOD_ID, value = Dist.CLIENT)
public final class ClientSetupNeoForge {
    private ClientSetupNeoForge() {}

    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        ClientSetup.registerLayers(event::registerLayerDefinition);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        ClientSetup.registerRenderers(event::registerEntityRenderer);
    }
}
