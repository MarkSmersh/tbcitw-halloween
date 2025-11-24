package com.qekkk.tbcitwhalloween.entity.client;

import com.qekkk.tbcitwhalloween.TBCITWHalloween;
import com.qekkk.tbcitwhalloween.entity.Mahoraga;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class MahoragaRenderer extends MobRenderer<Mahoraga, MahoragaModel<Mahoraga>> {
    public MahoragaRenderer(EntityRendererProvider.Context ctx) {
        super(
                ctx,
                new MahoragaModel<>(ctx.bakeLayer(ModelLayers.MAHORAGA_LAYER)),
                2f);
    }

    @Override
    public ResourceLocation getTextureLocation(Mahoraga entity) {
        return new ResourceLocation(TBCITWHalloween.MODID, "textures/entity/mahoraga.png");
    }

}
