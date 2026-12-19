package com.josebieco.dirtcheapgolems.client;

import com.josebieco.dirtcheapgolems.entity.BasaltGolem;
import com.josebieco.dirtcheapgolems.entity.EndStoneGolem;
import com.josebieco.dirtcheapgolems.entity.GravelGolem;
import com.josebieco.dirtcheapgolems.entity.NetherrackGolem;
import com.josebieco.dirtcheapgolems.registry.ModEntities;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;

import java.util.function.BiConsumer;
import java.util.function.Supplier;

/**
 * Client-only registrations, called by each loader's client entry point.
 * Only loaded on the client; common code never references this package.
 */
public final class ClientSetup {
    private ClientSetup() {}

    /** Matches Forge's and NeoForge's {@code registerEntityRenderer} and Fabric's {@code EntityRendererRegistry.register}. */
    public interface RendererSink {
        <T extends Entity> void registerEntityRenderer(EntityType<? extends T> type, EntityRendererProvider<T> provider);
    }

    public static void registerLayers(BiConsumer<ModelLayerLocation, Supplier<LayerDefinition>> event) {
        event.accept(CheapGolemModel.DIRT, CheapGolemModel::createDirtLayer);
        event.accept(CheapGolemModel.SAND, CheapGolemModel::createSandLayer);
        event.accept(CheapGolemModel.NETHERRACK, CheapGolemModel::createNetherrackLayer);
        event.accept(CheapGolemModel.END_STONE, CheapGolemModel::createEndStoneLayer);
        event.accept(CheapGolemModel.GRAVEL, CheapGolemModel::createGravelLayer);
        event.accept(CheapGolemModel.BASALT, CheapGolemModel::createBasaltLayer);
        event.accept(CheapGolemModel.MOSS, CheapGolemModel::createMossLayer);
        event.accept(CheapGolemModel.COBBLESTONE, CheapGolemModel::createCobblestoneLayer);
        event.accept(CheapGolemModel.ICE, CheapGolemModel::createIceLayer);
        event.accept(CheapGolemModel.SOUL_SAND, CheapGolemModel::createSoulSandLayer);
    }

    public static void registerRenderers(RendererSink event) {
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
