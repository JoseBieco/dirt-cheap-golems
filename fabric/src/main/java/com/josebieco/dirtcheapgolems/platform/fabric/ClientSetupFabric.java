package com.josebieco.dirtcheapgolems.platform.fabric;

import com.josebieco.dirtcheapgolems.client.ClientSetup;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;

public final class ClientSetupFabric implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientSetup.registerLayers((layer, definition) -> ModelLayerRegistry.registerModelLayer(layer, definition::get));
        ClientSetup.registerRenderers(EntityRendererRegistry::register);
    }
}
