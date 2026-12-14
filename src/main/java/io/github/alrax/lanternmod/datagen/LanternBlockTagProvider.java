package io.github.alrax.lanternmod.datagen;

import java.util.concurrent.CompletableFuture;

import io.github.alrax.lanternmod.block.LanternVariant;
import io.github.alrax.lanternmod.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.BlockItemTags;

public class LanternBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
    public LanternBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        var lanterns = builder(BlockItemTags.LANTERNS);
        for (LanternVariant variant : ModBlocks.lanternVariants()) {
            lanterns.add(BuiltInRegistries.BLOCK.getResourceKey(variant.block()).orElseThrow());
        }
    }
}
