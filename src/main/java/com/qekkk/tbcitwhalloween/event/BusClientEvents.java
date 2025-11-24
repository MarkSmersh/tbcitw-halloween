package com.qekkk.tbcitwhalloween.event;

import com.qekkk.tbcitwhalloween.TBCITWHalloween;
import com.qekkk.tbcitwhalloween.entity.client.MahoragaModel;
import com.qekkk.tbcitwhalloween.entity.client.MahoragaRenderer;
import com.qekkk.tbcitwhalloween.entity.client.ModelLayers;
import com.qekkk.tbcitwhalloween.registry.EntityRegistry;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.EntityRenderersEvent.RegisterLayerDefinitions;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;

@Mod.EventBusSubscriber(modid = TBCITWHalloween.MODID, bus = Bus.MOD, value = Dist.CLIENT)
public class BusClientEvents {
    @SubscribeEvent
    public static void registerLayer(RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ModelLayers.MAHORAGA_LAYER, MahoragaModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(EntityRegistry.MAHORAGA.get(), MahoragaRenderer::new);
    }
}
