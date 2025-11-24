package com.qekkk.tbcitwhalloween.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.qekkk.tbcitwhalloween.entity.Mahoraga;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

// Made with Blockbench 5.0.3

// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class MahoragaModel<T extends Entity> extends EntityModel<T> {
    // This layer location should be baked with EntityRendererProvider.Context in
    // the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = ModelLayers.MAHORAGA_LAYER;
    private final ModelPart head;
    private final ModelPart left_tendril;
    private final ModelPart right_tendril;
    private final ModelPart torso;
    private final ModelPart left_ribcage;
    private final ModelPart right_ribcage;
    private final ModelPart left_arm;
    private final ModelPart right_arm;
    private final ModelPart left_leg;
    private final ModelPart right_leg;

    public MahoragaModel(ModelPart root) {
        this.head = root.getChild("head");
        this.left_tendril = root.getChild("left_tendril");
        this.right_tendril = root.getChild("right_tendril");
        this.torso = root.getChild("torso");
        this.left_ribcage = root.getChild("left_ribcage");
        this.right_ribcage = root.getChild("right_ribcage");
        this.left_arm = root.getChild("left_arm");
        this.right_arm = root.getChild("right_arm");
        this.left_leg = root.getChild("left_leg");
        this.right_leg = root.getChild("right_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition head = partdefinition.addOrReplaceChild("head",
                CubeListBuilder.create().texOffs(82, 0)
                        .addBox(-6.0F, -3.0F, -6.0F, 12.0F, 3.0F, 11.0F, new CubeDeformation(0.0F))
                        .texOffs(87, 23).addBox(-6.0F, -12.0F, -6.0F, 12.0F, 6.0F, 6.0F, new CubeDeformation(0.0F))
                        .texOffs(85, 35).addBox(-6.0F, -12.0F, 0.0F, 12.0F, 9.0F, 8.0F, new CubeDeformation(0.0F))
                        .texOffs(26, 25).addBox(-9.0F, -15.0F, -7.0F, 18.0F, 0.0F, 18.0F, new CubeDeformation(0.0F))
                        .texOffs(60, 0).addBox(-3.0F, -9.0F, 7.0F, 6.0F, 20.0F, 5.0F, new CubeDeformation(0.0F))
                        .texOffs(90, 14).addBox(-5.0F, -6.0F, -5.0F, 10.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, -10.0F, -1.0F));

        PartDefinition left_tendril = partdefinition.addOrReplaceChild("left_tendril",
                CubeListBuilder.create().texOffs(-9, 27)
                        .addBox(-2.0F, 2.0F, -7.0F, 19.0F, 0.0F, 9.0F, new CubeDeformation(0.0F))
                        .texOffs(-9, 41).addBox(-5.0F, 5.0F, -3.0F, 19.0F, 0.0F, 9.0F, new CubeDeformation(0.0F))
                        .texOffs(0, 51).addBox(-2.0F, 4.0F, -4.0F, 11.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(0, 51).addBox(-5.0F, 1.0F, -8.0F, 11.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(8.0F, -22.0F, 0.0F));

        PartDefinition right_tendril = partdefinition.addOrReplaceChild("right_tendril",
                CubeListBuilder.create().texOffs(0, 21)
                        .addBox(-9.0F, 4.0F, -4.0F, 11.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(-9, 0).addBox(-17.0F, 5.0F, -3.0F, 19.0F, 0.0F, 9.0F, new CubeDeformation(0.0F))
                        .texOffs(-9, 12).addBox(-17.0F, 2.0F, -7.0F, 19.0F, 0.0F, 9.0F, new CubeDeformation(0.0F))
                        .texOffs(0, 9).addBox(-6.0F, 1.0F, -8.0F, 11.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-8.0F, -22.0F, 0.0F));

        PartDefinition torso = partdefinition.addOrReplaceChild("torso",
                CubeListBuilder.create().texOffs(0, 57)
                        .addBox(-9.0F, -13.0F, -4.0F, 18.0F, 10.0F, 11.0F, new CubeDeformation(0.0F))
                        .texOffs(4, 78).addBox(-8.0F, -3.0F, -3.0F, 16.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
                        .texOffs(2, 94).addBox(-8.0F, 3.0F, -4.0F, 16.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 3.0F, -1.0F));

        PartDefinition left_ribcage = partdefinition.addOrReplaceChild("left_ribcage", CubeListBuilder.create(),
                PartPose.offset(7.0F, 1.0F, -5.0F));

        PartDefinition right_ribcage = partdefinition.addOrReplaceChild("right_ribcage", CubeListBuilder.create(),
                PartPose.offset(-7.0F, 1.0F, -5.0F));

        PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(63, 56)
                .addBox(-4.0F, 0.0F, -4.0F, 7.0F, 20.0F, 8.0F, new CubeDeformation(0.0F)),
                PartPose.offset(13.0F, -10.0F, 0.0F));

        PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm",
                CubeListBuilder.create().texOffs(95, 56)
                        .addBox(-3.0F, 0.0F, -4.0F, 7.0F, 20.0F, 8.0F, new CubeDeformation(0.0F))
                        .texOffs(62, 38).addBox(-3.0F, 20.0F, -3.0F, 0.0F, 10.0F, 6.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-13.0F, -10.0F, 0.0F));

        PartDefinition left_leg = partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(98, 90)
                .addBox(-4.9F, -1.0F, -2.0F, 6.0F, 14.0F, 6.0F, new CubeDeformation(0.0F)),
                PartPose.offset(6.0F, 11.0F, -1.0F));

        PartDefinition right_leg = partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(67, 90).addBox(-1.1F, -1.0F, -2.0F, 6.0F, 14.0F, 6.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-6.0F, 11.0F, -1.0F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
            float headPitch) {
        // this.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw,
        // headPitch);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
            float red, float green, float blue, float alpha) {
        head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        left_tendril.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        right_tendril.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        torso.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        left_ribcage.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        right_ribcage.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        left_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        right_arm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        left_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        right_leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
