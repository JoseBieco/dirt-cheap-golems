package com.josebieco.dirtcheapgolems.platform.forge;

import com.josebieco.dirtcheapgolems.DirtCheapGolems;
import com.josebieco.dirtcheapgolems.client.ClientSetup;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DirtCheapGolems.MOD_ID, value = Dist.CLIENT)
public final class ClientSetupForge {
    private ClientSetupForge() {}

    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        ClientSetup.registerLayers(event::registerLayerDefinition);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        ClientSetup.registerRenderers(event::registerEntityRenderer);
    }
}
