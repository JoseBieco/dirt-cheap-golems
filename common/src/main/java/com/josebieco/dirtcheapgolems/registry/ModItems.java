package com.josebieco.dirtcheapgolems.registry;

import com.josebieco.dirtcheapgolems.DirtCheapGolems;
import com.josebieco.dirtcheapgolems.item.GolemCoreItem;
import com.josebieco.dirtcheapgolems.platform.Services;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.ItemLike;

import java.util.function.Consumer;
import java.util.function.Supplier;

public final class ModItems {
    public static final Supplier<Item> GOLEM_CORE = register("golem_core",
        () -> new GolemCoreItem(new Item.Properties().setId(key("golem_core"))));

    public static final Supplier<Item> DIRT_GOLEM_SPAWN_EGG = spawnEgg("dirt_golem_spawn_egg", ModEntities.DIRT_GOLEM::get);
    public static final Supplier<Item> SAND_GOLEM_SPAWN_EGG = spawnEgg("sand_golem_spawn_egg", ModEntities.SAND_GOLEM::get);
    public static final Supplier<Item> NETHERRACK_GOLEM_SPAWN_EGG = spawnEgg("netherrack_golem_spawn_egg", ModEntities.NETHERRACK_GOLEM::get);
    public static final Supplier<Item> END_STONE_GOLEM_SPAWN_EGG = spawnEgg("end_stone_golem_spawn_egg", ModEntities.END_STONE_GOLEM::get);

    public static final Supplier<Item> GRAVEL_GOLEM_SPAWN_EGG = spawnEgg("gravel_golem_spawn_egg", ModEntities.GRAVEL_GOLEM::get);
    public static final Supplier<Item> BASALT_GOLEM_SPAWN_EGG = spawnEgg("basalt_golem_spawn_egg", ModEntities.BASALT_GOLEM::get);
    public static final Supplier<Item> MOSS_GOLEM_SPAWN_EGG = spawnEgg("moss_golem_spawn_egg", ModEntities.MOSS_GOLEM::get);
    public static final Supplier<Item> COBBLESTONE_GOLEM_SPAWN_EGG = spawnEgg("cobblestone_golem_spawn_egg", ModEntities.COBBLESTONE_GOLEM::get);
    public static final Supplier<Item> ICE_GOLEM_SPAWN_EGG = spawnEgg("ice_golem_spawn_egg", ModEntities.ICE_GOLEM::get);
    public static final Supplier<Item> SOUL_SAND_GOLEM_SPAWN_EGG = spawnEgg("soul_sand_golem_spawn_egg", ModEntities.SOUL_SAND_GOLEM::get);

    // Vanilla keeps these keys private (Forge and NeoForge widen them).
    private static final ResourceKey<CreativeModeTab> INGREDIENTS = ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.withDefaultNamespace("ingredients"));
    private static final ResourceKey<CreativeModeTab> SPAWN_EGGS = ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.withDefaultNamespace("spawn_eggs"));

    private ModItems() {}

    private static Supplier<Item> spawnEgg(String name, Supplier<? extends EntityType<?>> type) {
        return register(name, () -> new SpawnEggItem(new Item.Properties().spawnEgg(type.get()).setId(key(name))));
    }

    private static Supplier<Item> register(String name, Supplier<Item> factory) {
        return Services.PLATFORM.register(BuiltInRegistries.ITEM, name, factory);
    }

    private static ResourceKey<Item> key(String name) {
        return ResourceKey.create(Registries.ITEM, DirtCheapGolems.id(name));
    }

    /** Loads the class, which registers the entries. */
    public static void init() {}

    /** Items this mod adds to the vanilla creative tab {@code tab}; each loader calls it from its tab event. */
    public static void addCreative(ResourceKey<CreativeModeTab> tab, Consumer<ItemLike> event) {
        if (tab.equals(INGREDIENTS))
            event.accept(GOLEM_CORE.get());
        if (tab.equals(SPAWN_EGGS)) {
            event.accept(DIRT_GOLEM_SPAWN_EGG.get());
            event.accept(SAND_GOLEM_SPAWN_EGG.get());
            event.accept(NETHERRACK_GOLEM_SPAWN_EGG.get());
            event.accept(END_STONE_GOLEM_SPAWN_EGG.get());
            event.accept(GRAVEL_GOLEM_SPAWN_EGG.get());
            event.accept(BASALT_GOLEM_SPAWN_EGG.get());
            event.accept(MOSS_GOLEM_SPAWN_EGG.get());
            event.accept(COBBLESTONE_GOLEM_SPAWN_EGG.get());
            event.accept(ICE_GOLEM_SPAWN_EGG.get());
            event.accept(SOUL_SAND_GOLEM_SPAWN_EGG.get());
        }
    }
}
