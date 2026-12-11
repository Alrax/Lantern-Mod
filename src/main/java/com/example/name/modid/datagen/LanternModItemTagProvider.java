package com.example.name.modid.datagen;

import java.util.concurrent.CompletableFuture;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.TagKey;

public class LanternModItemTagProvider extends FabricTagProvider.ItemTagProvider {
    private static final TagKey<Item> LANTERNS = TagKey.of(RegistryKeys.ITEM, LanternModBlockTagProvider.LANTERNS_ID);

    public LanternModItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registries,
            LanternModBlockTagProvider blockTags) {
        super(output, registries, blockTags);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup registries) {
        copy(LanternModBlockTagProvider.LANTERNS, LANTERNS);
    }
}
