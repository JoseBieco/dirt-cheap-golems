package com.josebieco.dirtcheapgolems.registry;

import com.josebieco.dirtcheapgolems.DirtCheapGolems;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.Block;

public final class ModTags {
    private ModTags() {}

    /** Convention tags shared by Forge, NeoForge and Fabric. */
    public static final class EntityTypes {
        public static final TagKey<EntityType<?>> BOSSES = TagKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath("c", "bosses"));

        private EntityTypes() {}
    }

    /** Golem material tags (spec §5.3). Modpacks may change them via datapack. */
    public static final class Blocks {
        public static final TagKey<Block> MATERIAL_DIRT = material("dirt");
        public static final TagKey<Block> MATERIAL_SAND = material("sand");
        public static final TagKey<Block> MATERIAL_NETHERRACK = material("netherrack");
        public static final TagKey<Block> MATERIAL_END_STONE = material("end_stone");
        public static final TagKey<Block> MATERIAL_GRAVEL = material("gravel");
        public static final TagKey<Block> MATERIAL_BASALT = material("basalt");
        public static final TagKey<Block> MATERIAL_MOSS = material("moss");
        public static final TagKey<Block> MATERIAL_COBBLESTONE = material("cobblestone");
        public static final TagKey<Block> MATERIAL_ICE = material("ice");
        public static final TagKey<Block> MATERIAL_SOUL_SAND = material("soul_sand");

        private Blocks() {}

        private static TagKey<Block> material(String name) {
            return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(DirtCheapGolems.MOD_ID, "materials/" + name));
        }
    }
}
