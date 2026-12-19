package com.josebieco.dirtcheapgolems.registry;

import com.josebieco.dirtcheapgolems.DirtCheapGolems;
import com.josebieco.dirtcheapgolems.entity.AbstractCheapGolem;
import com.josebieco.dirtcheapgolems.entity.BasaltGolem;
import com.josebieco.dirtcheapgolems.entity.CobblestoneGolem;
import com.josebieco.dirtcheapgolems.entity.IceGolem;
import com.josebieco.dirtcheapgolems.entity.MossGolem;
import com.josebieco.dirtcheapgolems.entity.SoulSandGolem;
import com.josebieco.dirtcheapgolems.entity.DirtGolem;
import com.josebieco.dirtcheapgolems.entity.EndStoneGolem;
import com.josebieco.dirtcheapgolems.entity.GravelGolem;
import com.josebieco.dirtcheapgolems.entity.NetherrackGolem;
import com.josebieco.dirtcheapgolems.entity.SandGolem;
import com.josebieco.dirtcheapgolems.entity.projectile.FlintShard;
import com.josebieco.dirtcheapgolems.entity.projectile.SandBlast;
import com.josebieco.dirtcheapgolems.platform.Services;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

import java.util.function.BiConsumer;
import java.util.function.Supplier;

public final class ModEntities {

    public static final Supplier<EntityType<DirtGolem>> DIRT_GOLEM = golem("dirt_golem", DirtGolem::new);
    public static final Supplier<EntityType<SandGolem>> SAND_GOLEM = golem("sand_golem", SandGolem::new);
    public static final Supplier<EntityType<NetherrackGolem>> NETHERRACK_GOLEM = register("netherrack_golem",
        () -> EntityType.Builder.of(NetherrackGolem::new, MobCategory.MISC)
            .sized(0.6F, 0.9F)
            .clientTrackingRange(8)
            .fireImmune()
            .build(key("netherrack_golem")));

    public static final Supplier<EntityType<EndStoneGolem>> END_STONE_GOLEM = golem("end_stone_golem", EndStoneGolem::new);

    public static final Supplier<EntityType<GravelGolem>> GRAVEL_GOLEM = register("gravel_golem",
        () -> EntityType.Builder.of(GravelGolem::new, MobCategory.MISC)
            .sized(0.7F, 0.9F)
            .clientTrackingRange(8)
            .build(key("gravel_golem")));

    public static final Supplier<EntityType<BasaltGolem>> BASALT_GOLEM = register("basalt_golem",
        () -> EntityType.Builder.of(BasaltGolem::new, MobCategory.MISC)
            .sized(0.8F, 1.2F)
            .clientTrackingRange(8)
            .build(key("basalt_golem")));

    public static final Supplier<EntityType<MossGolem>> MOSS_GOLEM = golem("moss_golem", MossGolem::new);
    public static final Supplier<EntityType<CobblestoneGolem>> COBBLESTONE_GOLEM = register("cobblestone_golem",
        () -> EntityType.Builder.of(CobblestoneGolem::new, MobCategory.MISC)
            .sized(0.8F, 1.2F)
            .clientTrackingRange(8)
            .build(key("cobblestone_golem")));
    public static final Supplier<EntityType<IceGolem>> ICE_GOLEM = golem("ice_golem", IceGolem::new);
    public static final Supplier<EntityType<SoulSandGolem>> SOUL_SAND_GOLEM = golem("soul_sand_golem", SoulSandGolem::new);

    public static final Supplier<EntityType<FlintShard>> FLINT_SHARD = register("flint_shard",
        () -> EntityType.Builder.<FlintShard>of(FlintShard::new, MobCategory.MISC)
            .sized(0.25F, 0.25F)
            .clientTrackingRange(4)
            .updateInterval(10)
            .build(key("flint_shard")));

    public static final Supplier<EntityType<SandBlast>> SAND_BLAST = register("sand_blast",
        () -> EntityType.Builder.<SandBlast>of(SandBlast::new, MobCategory.MISC)
            .sized(0.25F, 0.25F)
            .clientTrackingRange(4)
            .updateInterval(10)
            .build(key("sand_blast")));

    private ModEntities() {}

    private static <T extends Entity> Supplier<EntityType<T>> golem(String name, EntityType.EntityFactory<T> factory) {
        return register(name, () -> EntityType.Builder.of(factory, MobCategory.MISC)
            .sized(0.6F, 0.9F)
            .clientTrackingRange(8)
            .build(key(name)));
    }

    private static <T extends Entity> Supplier<EntityType<T>> register(String name, Supplier<EntityType<T>> factory) {
        return Services.PLATFORM.register(BuiltInRegistries.ENTITY_TYPE, name, factory);
    }

    private static ResourceKey<EntityType<?>> key(String name) {
        return ResourceKey.create(Registries.ENTITY_TYPE, DirtCheapGolems.id(name));
    }

    /** Loads the class, which registers the entries. */
    public static void init() {}

    /** Default attributes of every golem; each loader hands them to its attribute registry. */
    public static void createAttributes(BiConsumer<EntityType<? extends LivingEntity>, AttributeSupplier> event) {
        event.accept(DIRT_GOLEM.get(), AbstractCheapGolem.createBaseAttributes().build());
        event.accept(SAND_GOLEM.get(), SandGolem.createAttributes().build());
        event.accept(NETHERRACK_GOLEM.get(), NetherrackGolem.createAttributes().build());
        event.accept(END_STONE_GOLEM.get(), EndStoneGolem.createAttributes().build());
        event.accept(GRAVEL_GOLEM.get(), GravelGolem.createAttributes().build());
        event.accept(BASALT_GOLEM.get(), BasaltGolem.createAttributes().build());
        event.accept(MOSS_GOLEM.get(), AbstractCheapGolem.createBaseAttributes().build());
        event.accept(COBBLESTONE_GOLEM.get(), CobblestoneGolem.createAttributes().build());
        event.accept(ICE_GOLEM.get(), AbstractCheapGolem.createBaseAttributes().build());
        event.accept(SOUL_SAND_GOLEM.get(), SoulSandGolem.createAttributes().build());
    }
}
