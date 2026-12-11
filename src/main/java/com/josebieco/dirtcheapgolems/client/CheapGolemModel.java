package com.josebieco.dirtcheapgolems.client;

import com.josebieco.dirtcheapgolems.DirtCheapGolems;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

/**
 * Model of every cheap golem. Each golem has its own mesh (one layer each, made in Blockbench, sources in art/)
 * but all share the same bones (head, body, arms, legs), so one animation drives them all.
 */
public class CheapGolemModel extends EntityModel<CheapGolemRenderState> {
    public static final ModelLayerLocation DIRT = layer("dirt_golem");
    public static final ModelLayerLocation SAND = layer("sand_golem");
    public static final ModelLayerLocation NETHERRACK = layer("netherrack_golem");
    public static final ModelLayerLocation END_STONE = layer("end_stone_golem");
    public static final ModelLayerLocation GRAVEL = layer("gravel_golem");
    public static final ModelLayerLocation BASALT = layer("basalt_golem");
    public static final ModelLayerLocation MOSS = layer("moss_golem");
    public static final ModelLayerLocation COBBLESTONE = layer("cobblestone_golem");
    public static final ModelLayerLocation ICE = layer("ice_golem");
    public static final ModelLayerLocation SOUL_SAND = layer("soul_sand_golem");

    private static ModelLayerLocation layer(String name) {
        return new ModelLayerLocation(Identifier.fromNamespaceAndPath(DirtCheapGolems.MOD_ID, name), "main");
    }

    private final ModelPart head;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;

    public CheapGolemModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
    }

    /** Exported from art/dirt_golem.bbmodel (Blockbench, Modded Entity). */
    public static LayerDefinition createDirtLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.5F, -7.0F, -3.0F, 9.0F, 7.0F, 6.0F)
            .texOffs(39, 34).addBox(-2.5F, -4.0F, -3.5F, 5.0F, 3.0F, 1.0F)
            .texOffs(5, 41).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 2.0F, 1.0F)
            .texOffs(10, 41).addBox(0.5F, -5.0F, 2.5F, 2.0F, 2.0F, 1.0F),
            PartPose.offset(0.0F, 19.0F, 0.0F));
        root.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(31, 0).addBox(-3.5F, -6.0F, -3.5F, 7.0F, 6.0F, 6.0F)
            .texOffs(26, 14).addBox(-4.0F, -7.0F, -4.0F, 8.0F, 2.0F, 7.0F)
            .texOffs(52, 34).addBox(-0.5F, -3.0F, -4.5F, 1.0F, 2.0F, 1.0F)
            .texOffs(17, 41).addBox(-3.0F, -4.0F, -4.5F, 6.0F, 1.0F, 1.0F)
            .texOffs(57, 34).addBox(1.0F, 0.0F, -4.5F, 1.0F, 2.0F, 1.0F)
            .texOffs(32, 41).addBox(-2.0F, 0.0F, -4.5F, 1.0F, 1.0F, 1.0F)
            .texOffs(0, 41).addBox(1.5F, -9.0F, -2.5F, 1.0F, 2.0F, 1.0F)
            .texOffs(37, 41).addBox(-2.5F, -8.0F, 0.5F, 1.0F, 1.0F, 1.0F)
            .texOffs(34, 34).addBox(-1.0F, -10.0F, -1.5F, 1.0F, 3.0F, 1.0F)
            .texOffs(42, 41).addBox(-3.0F, -10.0F, -1.5F, 2.0F, 1.0F, 1.0F)
            .texOffs(49, 41).addBox(0.0F, -11.0F, -1.5F, 1.0F, 1.0F, 1.0F),
            PartPose.offset(0.0F, 12.0F, 0.0F));
        root.addOrReplaceChild("right_arm", CubeListBuilder.create()
            .texOffs(0, 14).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 7.0F, 3.0F)
            .texOffs(0, 25).addBox(-2.0F, 6.0F, -2.0F, 4.0F, 3.5F, 4.0F)
            .texOffs(0, 34).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 1.5F, 4.0F),
            PartPose.offset(-6.0F, 12.5F, 0.0F));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create()
            .texOffs(13, 14).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 7.0F, 3.0F)
            .texOffs(17, 25).addBox(-2.0F, 6.0F, -2.0F, 4.0F, 3.5F, 4.0F)
            .texOffs(17, 34).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 1.5F, 4.0F)
            .texOffs(54, 41).addBox(-1.0F, 7.5F, -2.5F, 1.0F, 1.0F, 1.0F),
            PartPose.offset(6.0F, 12.5F, 0.0F));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create()
            .texOffs(34, 25).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F),
            PartPose.offset(-2.5F, 19.0F, 0.0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create()
            .texOffs(47, 25).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F),
            PartPose.offset(2.5F, 19.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    /** Exported from art/sand_golem.bbmodel (Blockbench, Modded Entity). */
    public static LayerDefinition createSandLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.0F, -8.0F, -3.0F, 8.0F, 8.0F, 6.0F)
            .texOffs(45, 50).addBox(-2.0F, -7.0F, -3.5F, 4.0F, 2.0F, 1.0F)
            .texOffs(29, 26).addBox(-2.5F, -7.0F, 3.0F, 5.0F, 5.0F, 2.0F)
            .texOffs(26, 15).addBox(-4.5F, -4.0F, -3.5F, 9.0F, 1.0F, 7.0F),
            PartPose.offset(0.0F, 20.0F, 0.0F));
        root.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(29, 0).addBox(-3.0F, -6.0F, -3.0F, 6.0F, 6.0F, 6.0F)
            .texOffs(13, 43).addBox(-2.0F, -4.0F, -6.0F, 4.0F, 4.0F, 1.0F)
            .texOffs(36, 50).addBox(-1.0F, -3.0F, -5.0F, 2.0F, 2.0F, 2.0F)
            .texOffs(27, 50).addBox(1.5F, -9.0F, 1.5F, 2.0F, 2.0F, 2.0F)
            .texOffs(18, 50).addBox(-3.5F, -9.0F, 1.5F, 2.0F, 2.0F, 2.0F)
            .texOffs(9, 50).addBox(1.5F, -9.0F, -3.5F, 2.0F, 2.0F, 2.0F)
            .texOffs(0, 50).addBox(-3.5F, -9.0F, -3.5F, 2.0F, 2.0F, 2.0F)
            .texOffs(0, 26).addBox(-3.5F, -7.0F, -3.5F, 7.0F, 1.0F, 7.0F),
            PartPose.offset(0.0F, 12.0F, 0.0F));
        root.addOrReplaceChild("right_arm", CubeListBuilder.create()
            .texOffs(0, 15).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 7.0F, 3.0F)
            .texOffs(17, 35).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 2.0F, 4.0F)
            .texOffs(44, 26).addBox(-2.0F, 6.0F, -2.0F, 4.0F, 3.0F, 4.0F),
            PartPose.offset(-5.5F, 13.0F, 0.0F));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create()
            .texOffs(13, 15).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 7.0F, 3.0F)
            .texOffs(34, 35).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 2.0F, 4.0F)
            .texOffs(0, 35).addBox(-2.0F, 6.0F, -2.0F, 4.0F, 3.0F, 4.0F),
            PartPose.offset(5.5F, 13.0F, 0.0F));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create()
            .texOffs(51, 35).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F)
            .texOffs(24, 43).addBox(-2.0F, 3.0F, -2.5F, 4.0F, 1.0F, 4.0F),
            PartPose.offset(-2.5F, 20.0F, 0.0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create()
            .texOffs(0, 43).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F)
            .texOffs(41, 43).addBox(-2.0F, 3.0F, -2.5F, 4.0F, 1.0F, 4.0F),
            PartPose.offset(2.5F, 20.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    /** Exported from art/netherrack_golem.bbmodel (Blockbench, Modded Entity). */
    public static LayerDefinition createNetherrackLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.0F, -6.0F, -3.0F, 8.0F, 6.0F, 6.0F)
            .texOffs(26, 39).addBox(-1.0F, -9.0F, 3.0F, 2.0F, 2.0F, 2.0F)
            .texOffs(17, 39).addBox(-3.0F, -10.0F, 1.0F, 2.0F, 2.0F, 2.0F)
            .texOffs(54, 31).addBox(1.0F, -11.0F, 0.0F, 2.0F, 3.0F, 2.0F)
            .texOffs(43, 31).addBox(-2.0F, -5.0F, -3.5F, 4.0F, 4.0F, 1.0F)
            .texOffs(26, 13).addBox(-3.5F, -8.0F, -1.0F, 7.0F, 3.0F, 5.0F),
            PartPose.offset(0.0F, 20.0F, 0.0F));
        root.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(29, 0).addBox(-3.0F, -4.0F, -4.0F, 6.0F, 5.0F, 5.0F)
            .texOffs(55, 39).addBox(1.0F, -5.0F, 0.0F, 1.0F, 1.0F, 1.0F)
            .texOffs(50, 39).addBox(-2.0F, -6.0F, -1.0F, 1.0F, 2.0F, 1.0F)
            .texOffs(45, 39).addBox(0.0F, -7.0F, -2.0F, 1.0F, 3.0F, 1.0F)
            .texOffs(40, 39).addBox(3.0F, -5.0F, -2.0F, 1.0F, 3.0F, 1.0F)
            .texOffs(35, 39).addBox(-4.0F, -5.0F, -2.0F, 1.0F, 3.0F, 1.0F)
            .texOffs(0, 39).addBox(-2.5F, 0.0F, -4.5F, 5.0F, 2.0F, 3.0F),
            PartPose.offset(0.0F, 14.0F, -2.0F));
        root.addOrReplaceChild("right_arm", CubeListBuilder.create()
            .texOffs(0, 23).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 3.0F, 4.0F)
            .texOffs(0, 13).addBox(-1.5F, 2.0F, -1.5F, 3.0F, 6.0F, 3.0F)
            .texOffs(17, 23).addBox(-2.0F, 6.5F, -2.0F, 4.0F, 3.0F, 4.0F),
            PartPose.offset(-5.5F, 14.0F, 0.0F));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create()
            .texOffs(34, 23).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 3.0F, 4.0F)
            .texOffs(13, 13).addBox(-1.5F, 2.0F, -1.5F, 3.0F, 6.0F, 3.0F)
            .texOffs(0, 31).addBox(-2.0F, 6.5F, -2.0F, 4.0F, 3.0F, 4.0F),
            PartPose.offset(5.5F, 14.0F, 0.0F));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create()
            .texOffs(17, 31).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F),
            PartPose.offset(-2.5F, 20.0F, 0.0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create()
            .texOffs(30, 31).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F),
            PartPose.offset(2.5F, 20.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    /** Exported from art/end_stone_golem.bbmodel (Blockbench, Modded Entity). */
    public static LayerDefinition createEndStoneLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.0F, -6.0F, -3.0F, 8.0F, 6.0F, 6.0F)
            .texOffs(40, 38).addBox(-1.0F, -4.0F, 6.0F, 2.0F, 2.0F, 1.0F)
            .texOffs(34, 30).addBox(-3.5F, -5.5F, 2.5F, 7.0F, 2.0F, 4.0F)
            .texOffs(0, 13).addBox(-3.0F, -5.0F, 3.0F, 6.0F, 5.0F, 3.0F)
            .texOffs(0, 38).addBox(-2.0F, 3.0F, -1.0F, 4.0F, 2.0F, 2.0F)
            .texOffs(0, 22).addBox(-3.0F, 0.0F, -2.0F, 6.0F, 3.0F, 4.0F),
            PartPose.offset(0.0F, 16.0F, 0.0F));
        root.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(29, 0).addBox(-3.0F, -6.0F, -3.0F, 6.0F, 6.0F, 6.0F)
            .texOffs(17, 43).addBox(-2.0F, -8.0F, 0.0F, 1.0F, 1.0F, 1.0F)
            .texOffs(13, 38).addBox(-1.0F, -10.0F, -1.0F, 2.0F, 2.0F, 2.0F)
            .texOffs(47, 38).addBox(-0.5F, -8.0F, -0.5F, 1.0F, 2.0F, 1.0F)
            .texOffs(0, 43).addBox(-3.5F, -4.0F, -3.5F, 7.0F, 1.0F, 1.0F),
            PartPose.offset(0.0F, 10.0F, 0.0F));
        root.addOrReplaceChild("right_arm", CubeListBuilder.create()
            .texOffs(21, 22).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 3.0F, 4.0F)
            .texOffs(19, 13).addBox(-1.5F, 1.5F, -1.5F, 3.0F, 5.0F, 3.0F)
            .texOffs(38, 22).addBox(-2.0F, 6.5F, -2.0F, 4.0F, 3.0F, 4.0F),
            PartPose.offset(-5.5F, 10.5F, 0.0F));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create()
            .texOffs(0, 30).addBox(-2.0F, -1.5F, -2.0F, 4.0F, 3.0F, 4.0F)
            .texOffs(32, 13).addBox(-1.5F, 1.5F, -1.5F, 3.0F, 5.0F, 3.0F)
            .texOffs(17, 30).addBox(-2.0F, 6.5F, -2.0F, 4.0F, 3.0F, 4.0F),
            PartPose.offset(5.5F, 10.5F, 0.0F));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create()
            .texOffs(22, 38).addBox(-1.0F, 1.0F, -1.0F, 2.0F, 2.0F, 2.0F),
            PartPose.offset(-3.0F, 20.0F, 0.0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create()
            .texOffs(31, 38).addBox(-1.0F, 2.0F, -1.0F, 2.0F, 2.0F, 2.0F)
            .texOffs(22, 43).addBox(-1.0F, 1.0F, -0.5F, 1.0F, 1.0F, 1.0F),
            PartPose.offset(3.0F, 20.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    /** Exported from art/gravel_golem.bbmodel (Blockbench, Modded Entity). */
    public static LayerDefinition createGravelLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-5.0F, -6.0F, -3.5F, 10.0F, 6.0F, 7.0F)
            .texOffs(26, 39).addBox(2.0F, -2.0F, -4.5F, 2.0F, 1.0F, 1.0F)
            .texOffs(21, 39).addBox(-4.0F, -3.0F, -4.5F, 1.0F, 1.0F, 1.0F)
            .texOffs(14, 39).addBox(2.0F, -5.0F, 3.0F, 2.0F, 2.0F, 1.0F)
            .texOffs(7, 39).addBox(-4.0F, -8.0F, 3.0F, 2.0F, 3.0F, 1.0F)
            .texOffs(39, 32).addBox(-2.0F, -12.0F, -1.0F, 1.0F, 3.0F, 2.0F)
            .texOffs(0, 39).addBox(1.0F, -10.5F, 0.0F, 2.0F, 3.0F, 1.0F)
            .texOffs(46, 32).addBox(-2.0F, -9.0F, -1.0F, 4.0F, 1.0F, 3.0F)
            .texOffs(21, 23).addBox(-4.0F, -8.0F, -2.5F, 8.0F, 2.0F, 5.0F),
            PartPose.offset(0.0F, 21.0F, 0.0F));
        root.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(35, 0).addBox(-2.5F, -3.0F, -3.5F, 5.0F, 4.0F, 4.0F)
            .texOffs(33, 39).addBox(-3.0F, -2.0F, -4.5F, 6.0F, 1.0F, 1.0F),
            PartPose.offset(0.0F, 15.0F, -3.0F));
        root.addOrReplaceChild("right_arm", CubeListBuilder.create()
            .texOffs(0, 14).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F)
            .texOffs(48, 23).addBox(-1.5F, 3.0F, -1.5F, 3.0F, 3.0F, 3.0F)
            .texOffs(17, 14).addBox(-2.5F, 6.0F, -2.5F, 5.0F, 3.0F, 5.0F),
            PartPose.offset(-7.0F, 15.0F, 0.0F));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create()
            .texOffs(38, 14).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F)
            .texOffs(0, 32).addBox(-1.5F, 3.0F, -1.5F, 3.0F, 3.0F, 3.0F)
            .texOffs(0, 23).addBox(-2.5F, 6.0F, -2.5F, 5.0F, 3.0F, 5.0F),
            PartPose.offset(7.0F, 15.0F, 0.0F));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create()
            .texOffs(13, 32).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F),
            PartPose.offset(-3.0F, 21.0F, 0.0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create()
            .texOffs(26, 32).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 3.0F, 3.0F),
            PartPose.offset(3.0F, 21.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    /** Exported from art/basalt_golem.bbmodel (Blockbench, Modded Entity). */
    public static LayerDefinition createBasaltLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-5.0F, -9.0F, -3.5F, 10.0F, 8.0F, 7.0F)
            .texOffs(42, 61).addBox(-3.0F, -8.0F, 3.0F, 2.0F, 4.0F, 2.0F)
            .texOffs(17, 40).addBox(1.0F, -10.0F, 3.0F, 2.0F, 7.0F, 2.0F)
            .texOffs(21, 61).addBox(-4.0F, -8.0F, -4.5F, 8.0F, 5.0F, 1.5F)
            .texOffs(0, 29).addBox(-5.5F, -2.0F, -4.0F, 11.0F, 2.0F, 8.0F),
            PartPose.offset(0.0F, 18.0F, 0.0F));
        root.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(0, 16).addBox(-3.0F, -6.0F, -3.0F, 6.0F, 6.0F, 6.0F)
            .texOffs(18, 70).addBox(-2.5F, -3.0F, -3.5F, 5.0F, 1.0F, 1.0F)
            .texOffs(21, 51).addBox(-1.0F, -7.0F, -3.5F, 2.0F, 1.0F, 7.0F),
            PartPose.offset(0.0F, 9.0F, -1.0F));
        root.addOrReplaceChild("right_arm", CubeListBuilder.create()
            .texOffs(26, 40).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 4.0F, 5.0F)
            .texOffs(51, 61).addBox(-0.5F, -6.0F, -1.5F, 2.0F, 4.0F, 2.0F)
            .texOffs(0, 70).addBox(-2.5F, -4.0F, 0.0F, 2.0F, 2.0F, 2.0F)
            .texOffs(25, 16).addBox(-2.0F, 2.0F, -2.0F, 4.0F, 7.0F, 4.0F)
            .texOffs(40, 51).addBox(-2.5F, 9.0F, -2.5F, 5.0F, 3.0F, 5.0F),
            PartPose.offset(-7.5F, 10.0F, 0.0F));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create()
            .texOffs(0, 51).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 4.0F, 5.0F)
            .texOffs(42, 16).addBox(-2.0F, 2.0F, -2.0F, 4.0F, 7.0F, 4.0F)
            .texOffs(0, 61).addBox(-2.5F, 9.0F, -2.5F, 5.0F, 3.0F, 5.0F)
            .texOffs(35, 0).addBox(-3.5F, 1.0F, -4.5F, 7.0F, 11.0F, 2.0F)
            .texOffs(9, 70).addBox(-1.5F, 5.0F, -5.5F, 3.0F, 3.0F, 1.0F),
            PartPose.offset(7.5F, 10.0F, 0.0F));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create()
            .texOffs(39, 29).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F),
            PartPose.offset(-3.0F, 18.0F, 0.0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create()
            .texOffs(0, 40).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F),
            PartPose.offset(3.0F, 18.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 128);
    }

    /** Exported from art/soul_sand_golem.bbmodel (Blockbench, Modded Entity). */
    public static LayerDefinition createSoulSandLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.0F, -8.0F, -3.0F, 8.0F, 8.0F, 6.0F)
            .texOffs(52, 35).addBox(-2.0F, -3.0F, -3.5F, 1.0F, 1.0F, 1.0F)
            .texOffs(47, 35).addBox(1.0F, -4.0F, -3.5F, 1.0F, 1.0F, 1.0F)
            .texOffs(26, 15).addBox(-4.5F, -9.0F, -3.5F, 9.0F, 2.0F, 7.0F),
            PartPose.offset(0.0F, 20.0F, 0.0F));
        root.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(29, 0).addBox(-3.0F, -6.0F, -3.0F, 6.0F, 6.0F, 6.0F)
            .texOffs(33, 35).addBox(3.0F, -7.0F, -1.0F, 1.0F, 3.0F, 1.0F)
            .texOffs(28, 35).addBox(-4.0F, -7.0F, -1.0F, 1.0F, 3.0F, 1.0F)
            .texOffs(0, 35).addBox(-1.0F, -7.0F, -2.0F, 2.0F, 1.0F, 5.0F),
            PartPose.offset(0.0F, 12.0F, 0.0F));
        root.addOrReplaceChild("right_arm", CubeListBuilder.create()
            .texOffs(0, 15).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 8.0F, 3.0F)
            .texOffs(0, 27).addBox(-2.0F, 6.0F, -2.0F, 4.0F, 3.0F, 4.0F)
            .texOffs(38, 35).addBox(-0.5F, 6.5F, -4.5F, 1.0F, 1.0F, 3.0F)
            .texOffs(15, 35).addBox(-1.5F, 7.5F, -5.5F, 3.0F, 3.0F, 3.0F),
            PartPose.offset(-5.5F, 13.0F, 0.0F));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create()
            .texOffs(13, 15).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 8.0F, 3.0F)
            .texOffs(17, 27).addBox(-2.0F, 6.0F, -2.0F, 4.0F, 3.0F, 4.0F),
            PartPose.offset(5.5F, 13.0F, 0.0F));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create()
            .texOffs(34, 27).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F),
            PartPose.offset(-2.5F, 20.0F, 0.0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create()
            .texOffs(47, 27).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F),
            PartPose.offset(2.5F, 20.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    /** Exported from art/moss_golem.bbmodel (Blockbench, Modded Entity). */
    public static LayerDefinition createMossLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.0F, -7.0F, -3.0F, 8.0F, 7.0F, 6.0F)
            .texOffs(23, 43).addBox(-3.0F, -4.0F, -3.5F, 2.0F, 2.0F, 1.0F)
            .texOffs(0, 14).addBox(-4.5F, -7.5F, -3.5F, 9.0F, 2.5F, 7.0F),
            PartPose.offset(0.0F, 20.0F, 0.0F));
        root.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(29, 0).addBox(-3.0F, -6.0F, -3.0F, 6.0F, 6.0F, 6.0F)
            .texOffs(0, 43).addBox(-3.5F, -5.0F, 2.5F, 1.0F, 4.0F, 1.0F)
            .texOffs(53, 43).addBox(-3.5F, -5.0F, -3.5F, 1.0F, 2.0F, 1.0F)
            .texOffs(5, 43).addBox(2.5F, -5.0F, 2.5F, 1.0F, 3.0F, 1.0F)
            .texOffs(48, 43).addBox(0.0F, -9.0F, 1.0F, 1.0F, 2.0F, 1.0F)
            .texOffs(39, 43).addBox(-3.0F, -8.0F, 0.0F, 2.0F, 1.0F, 2.0F)
            .texOffs(30, 43).addBox(0.0F, -8.0F, -2.0F, 2.0F, 1.0F, 2.0F)
            .texOffs(0, 25).addBox(-3.5F, -7.0F, -3.5F, 7.0F, 2.0F, 7.0F),
            PartPose.offset(0.0F, 13.0F, 0.0F));
        root.addOrReplaceChild("right_arm", CubeListBuilder.create()
            .texOffs(26, 35).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.05F))
            .texOffs(33, 14).addBox(-1.5F, 0.5F, -1.5F, 3.0F, 7.0F, 3.0F)
            .texOffs(29, 25).addBox(-2.0F, 6.5F, -2.0F, 4.0F, 3.0F, 4.0F)
            .texOffs(58, 43).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 1.0F, 1.0F)
            .texOffs(10, 43).addBox(-1.5F, -3.0F, -1.0F, 3.0F, 1.0F, 3.0F),
            PartPose.offset(-5.5F, 13.5F, 0.0F));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create()
            .texOffs(43, 35).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.05F))
            .texOffs(46, 14).addBox(-1.5F, 0.5F, -1.5F, 3.0F, 7.0F, 3.0F)
            .texOffs(46, 25).addBox(-2.0F, 6.5F, -2.0F, 4.0F, 3.0F, 4.0F),
            PartPose.offset(5.5F, 13.5F, 0.0F));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create()
            .texOffs(0, 35).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.05F)),
            PartPose.offset(-2.5F, 20.0F, 0.0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create()
            .texOffs(13, 35).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.05F)),
            PartPose.offset(2.5F, 20.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    /** Exported from art/cobblestone_golem.bbmodel (Blockbench, Modded Entity). */
    public static LayerDefinition createCobblestoneLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-6.0F, -9.0F, -4.0F, 12.0F, 9.0F, 8.0F)
            .texOffs(36, 56).addBox(1.0F, -9.5F, -2.0F, 4.0F, 1.0F, 5.0F)
            .texOffs(13, 66).addBox(-4.0F, -6.0F, 3.5F, 3.0F, 3.0F, 1.5F)
            .texOffs(23, 56).addBox(0.0F, -9.0F, 3.5F, 4.0F, 4.0F, 2.0F, new CubeDeformation(0.05F))
            .texOffs(0, 66).addBox(-2.0F, -7.0F, -4.5F, 5.0F, 4.0F, 1.0F),
            PartPose.offset(0.0F, 18.0F, 0.0F));
        root.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(19, 18).addBox(-3.0F, -4.0F, -4.0F, 6.0F, 5.0F, 6.0F)
            .texOffs(24, 66).addBox(-0.5F, -2.0F, -5.0F, 1.0F, 2.0F, 1.0F)
            .texOffs(29, 66).addBox(-3.5F, -3.0F, -4.5F, 7.0F, 1.0F, 1.0F),
            PartPose.offset(0.0F, 9.0F, -1.0F));
        root.addOrReplaceChild("right_arm", CubeListBuilder.create()
            .texOffs(38, 44).addBox(-3.0F, -2.0F, -3.0F, 5.0F, 3.0F, 6.0F)
            .texOffs(41, 0).addBox(-2.5F, 1.0F, -2.5F, 4.0F, 8.0F, 5.0F)
            .texOffs(0, 32).addBox(-3.0F, 8.5F, -3.0F, 5.0F, 4.5F, 6.0F),
            PartPose.offset(-7.5F, 10.0F, 0.0F));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create()
            .texOffs(0, 56).addBox(-2.0F, -2.0F, -3.0F, 5.0F, 3.0F, 6.0F)
            .texOffs(0, 18).addBox(-1.5F, 1.0F, -2.5F, 4.0F, 8.0F, 5.0F)
            .texOffs(23, 32).addBox(-2.0F, 8.5F, -3.0F, 5.0F, 4.5F, 6.0F),
            PartPose.offset(7.5F, 10.0F, 0.0F));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create()
            .texOffs(0, 44).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 6.0F, 5.0F),
            PartPose.offset(-3.0F, 18.0F, 0.0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create()
            .texOffs(19, 44).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 6.0F, 5.0F),
            PartPose.offset(3.0F, 18.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 128);
    }

    /** Exported from art/ice_golem.bbmodel (Blockbench, Modded Entity). */
    public static LayerDefinition createIceLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.0F, -7.0F, -3.0F, 8.0F, 7.0F, 6.0F)
            .texOffs(0, 34).addBox(-1.0F, -8.0F, 2.5F, 2.0F, 5.0F, 2.0F)
            .texOffs(27, 34).addBox(-3.0F, -5.0F, -3.5F, 6.0F, 4.0F, 1.0F),
            PartPose.offset(0.0F, 20.0F, 0.0F));
        root.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(29, 0).addBox(-3.0F, -6.0F, -3.0F, 6.0F, 6.0F, 6.0F)
            .texOffs(9, 42).addBox(1.5F, 0.0F, -3.6F, 1.0F, 1.5F, 1.0F, new CubeDeformation(0.05F))
            .texOffs(0, 42).addBox(-3.0F, -8.0F, -1.0F, 1.5F, 2.0F, 1.5F)
            .texOffs(42, 34).addBox(1.5F, -8.5F, 0.0F, 1.5F, 2.5F, 1.5F)
            .texOffs(9, 34).addBox(-1.0F, -10.0F, -1.0F, 2.0F, 4.0F, 2.0F)
            .texOffs(26, 14).addBox(-3.5F, -6.5F, -3.5F, 7.0F, 1.0F, 7.0F),
            PartPose.offset(0.0F, 13.0F, 0.0F));
        root.addOrReplaceChild("right_arm", CubeListBuilder.create()
            .texOffs(18, 34).addBox(-1.0F, -3.5F, -1.0F, 2.0F, 3.5F, 2.0F)
            .texOffs(0, 14).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 7.0F, 3.0F)
            .texOffs(0, 25).addBox(-2.0F, 6.0F, -2.0F, 4.0F, 3.5F, 4.0F),
            PartPose.offset(-5.5F, 13.5F, 0.0F));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create()
            .texOffs(51, 34).addBox(-1.0F, -2.5F, -1.0F, 2.0F, 2.5F, 2.0F)
            .texOffs(13, 14).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 7.0F, 3.0F)
            .texOffs(17, 25).addBox(-2.0F, 6.0F, -2.0F, 4.0F, 3.5F, 4.0F),
            PartPose.offset(5.5F, 13.5F, 0.0F));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create()
            .texOffs(34, 25).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F),
            PartPose.offset(-2.5F, 20.0F, 0.0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create()
            .texOffs(47, 25).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F),
            PartPose.offset(2.5F, 20.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(CheapGolemRenderState state) {
        super.setupAnim(state);
        float pos = state.walkAnimationPos;
        float speed = state.walkAnimationSpeed;
        this.head.yRot = state.yRot * Mth.DEG_TO_RAD;
        this.head.xRot = state.xRot * Mth.DEG_TO_RAD;
        this.rightArm.xRot = (-0.2F + 1.5F * Mth.triangleWave(pos, 13.0F)) * speed;
        this.leftArm.xRot = (-0.2F - 1.5F * Mth.triangleWave(pos, 13.0F)) * speed;
        this.rightLeg.xRot = -1.5F * Mth.triangleWave(pos, 13.0F) * speed;
        this.leftLeg.xRot = 1.5F * Mth.triangleWave(pos, 13.0F) * speed;
    }
}
