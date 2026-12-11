package com.josebieco.dirtcheapgolems.client;

import com.josebieco.dirtcheapgolems.DirtCheapGolems;
import com.josebieco.dirtcheapgolems.entity.BasaltGolem;
import com.josebieco.dirtcheapgolems.entity.EndStoneGolem;
import com.josebieco.dirtcheapgolems.entity.GravelGolem;
import com.josebieco.dirtcheapgolems.entity.NetherrackGolem;
import com.josebieco.dirtcheapgolems.registry.ModEntities;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Client-only registrations. Only loaded on {@link Dist#CLIENT}; common code never references this package. */
@Mod.EventBusSubscriber(modid = DirtCheapGolems.MOD_ID, value = Dist.CLIENT)
public final class ClientSetup {
    private ClientSetup() {}

    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(CheapGolemModel.DIRT, CheapGolemModel::createDirtLayer);
        event.registerLayerDefinition(CheapGolemModel.SAND, CheapGolemModel::createSandLayer);
        event.registerLayerDefinition(CheapGolemModel.NETHERRACK, CheapGolemModel::createNetherrackLayer);
        event.registerLayerDefinition(CheapGolemModel.END_STONE, CheapGolemModel::createEndStoneLayer);
        event.registerLayerDefinition(CheapGolemModel.GRAVEL, CheapGolemModel::createGravelLayer);
        event.registerLayerDefinition(CheapGolemModel.BASALT, CheapGolemModel::createBasaltLayer);
        event.registerLayerDefinition(CheapGolemModel.MOSS, CheapGolemModel::createMossLayer);
        event.registerLayerDefinition(CheapGolemModel.COBBLESTONE, CheapGolemModel::createCobblestoneLayer);
        event.registerLayerDefinition(CheapGolemModel.ICE, CheapGolemModel::createIceLayer);
        event.registerLayerDefinition(CheapGolemModel.SOUL_SAND, CheapGolemModel::createSoulSandLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.DIRT_GOLEM.get(),
            context -> new CheapGolemRenderer<>(context, CheapGolemModel.DIRT, "dirt_golem"));
        event.registerEntityRenderer(ModEntities.SAND_GOLEM.get(),
            context -> new CheapGolemRenderer<>(context, CheapGolemModel.SAND, "sand_golem"));
        event.registerEntityRenderer(ModEntities.NETHERRACK_GOLEM.get(), context -> {
            var renderer = new CheapGolemRenderer<NetherrackGolem>(context, CheapGolemModel.NETHERRACK, "netherrack_golem");
            renderer.addEmissiveLayer(CheapGolemRenderer.texture("netherrack_golem_glow"));
            return renderer;
        });
        event.registerEntityRenderer(ModEntities.END_STONE_GOLEM.get(), context -> {
            var renderer = new CheapGolemRenderer<EndStoneGolem>(context, CheapGolemModel.END_STONE, "end_stone_golem");
            renderer.enableBobbing();
            return renderer;
        });
        event.registerEntityRenderer(ModEntities.GRAVEL_GOLEM.get(),
            context -> new CheapGolemRenderer<GravelGolem>(context, CheapGolemModel.GRAVEL, "gravel_golem"));
        event.registerEntityRenderer(ModEntities.BASALT_GOLEM.get(),
            context -> new CheapGolemRenderer<BasaltGolem>(context, CheapGolemModel.BASALT, "basalt_golem"));
        event.registerEntityRenderer(ModEntities.MOSS_GOLEM.get(),
            context -> new CheapGolemRenderer<>(context, CheapGolemModel.MOSS, "moss_golem"));
        event.registerEntityRenderer(ModEntities.COBBLESTONE_GOLEM.get(),
            context -> new CheapGolemRenderer<>(context, CheapGolemModel.COBBLESTONE, "cobblestone_golem"));
        event.registerEntityRenderer(ModEntities.ICE_GOLEM.get(),
            context -> new CheapGolemRenderer<>(context, CheapGolemModel.ICE, "ice_golem"));
        event.registerEntityRenderer(ModEntities.SOUL_SAND_GOLEM.get(), context -> {
            var renderer = new CheapGolemRenderer<>(context, CheapGolemModel.SOUL_SAND, "soul_sand_golem");
            renderer.addEmissiveLayer(CheapGolemRenderer.texture("soul_sand_golem_glow"));
            return renderer;
        });
        event.registerEntityRenderer(ModEntities.FLINT_SHARD.get(), context -> new ThrownItemRenderer<>(context, 0.5F, false));
        event.registerEntityRenderer(ModEntities.SAND_BLAST.get(), context -> new ThrownItemRenderer<>(context, 0.5F, false));
    }
}
