package com.qekkk.tbcitwhalloween.util;

import com.qekkk.tbcitwhalloween.registry.ItemRegistry;

import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

public class CustomItemProperties {
    public static void addItemProperties() {
        addCustomBow(ItemRegistry.THE_BRICK_OF_SUKUNA.get());
    }

    private static void addCustomBow(Item item) {
        ItemProperties.register(
                item,
                new ResourceLocation("pull"),
                (itemStack, clientLevel, livingEntity, n) -> {
                    if (livingEntity == null) {
                        return 0.0f;
                    }
                    if (livingEntity.getUseItem() != itemStack) {
                        return 0.0f;
                    }
                    return (float) (itemStack.getUseDuration() - livingEntity.getUseItemRemainingTicks()) / 20.0f;
                });

        ItemProperties.register(
                item,
                new ResourceLocation("pulling"),
                (itemStack, clientLevel, livingEntity,
                        n) -> livingEntity != null && livingEntity.isUsingItem()
                                && livingEntity.getUseItem() == itemStack
                                        ? 1.0f
                                        : 0.0f);
    }
}
