package com.qekkk.tbcitwhalloween.registry;

import com.qekkk.tbcitwhalloween.TBCITWHalloween;
import com.qekkk.tbcitwhalloween.item.TheBrickOfSukuna;

import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ItemRegistry {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS,
            TBCITWHalloween.MODID);

    public static final RegistryObject<Item> THE_BRICK_OF_SUKUNA = ITEMS.register("the_brick_of_sukuna",
            () -> new TheBrickOfSukuna(new Item.Properties().defaultDurability(1).durability(1).setNoRepair()));

    // public static final RegistryObject<Item> MAHORAGA_WHEEL =
    // ITEMS.register("mahoraga_wheel",
    // () -> new TheBrickOfSukuna(new Item.Properties()));

    // public static final RegistryObject<Item> MAHORAGA_WHEEL_CORRUPTED =
    // ITEMS.register("mahoraga_wheel_corrupted",
    // () -> new TheBrickOfSukuna(new Item.Properties()));

    public static final void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}
