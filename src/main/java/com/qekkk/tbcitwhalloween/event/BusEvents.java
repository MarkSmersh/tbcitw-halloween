package com.qekkk.tbcitwhalloween.event;

import com.qekkk.tbcitwhalloween.TBCITWHalloween;
import com.qekkk.tbcitwhalloween.entity.Mahoraga;
import com.qekkk.tbcitwhalloween.registry.EntityRegistry;

import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;

@Mod.EventBusSubscriber(modid = TBCITWHalloween.MODID, bus = Bus.MOD)
public class BusEvents {
    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(EntityRegistry.MAHORAGA.get(), Mahoraga.createAttributes().build());
    }

}
