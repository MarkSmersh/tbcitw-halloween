package com.qekkk.tbcitwhalloween.registry;

import com.qekkk.tbcitwhalloween.TBCITWHalloween;
import com.qekkk.tbcitwhalloween.entity.Mahoraga;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class EntityRegistry {

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPE = DeferredRegister
            .create(ForgeRegistries.ENTITY_TYPES, TBCITWHalloween.MODID);

    public static final RegistryObject<EntityType<Mahoraga>> MAHORAGA = ENTITY_TYPE.register(
            "mahoraga",
            () -> EntityType.Builder.of(Mahoraga::new, MobCategory.MONSTER).build("mahoraga"));

    public static void register(IEventBus modBusEvent) {
        ENTITY_TYPE.register(modBusEvent);
    }
}
