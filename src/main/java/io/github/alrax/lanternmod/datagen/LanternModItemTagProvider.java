package io.github.alrax.lanternmod.datagen;

import java.util.concurrent.CompletableFuture;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockItemTags;

public class LanternModItemTagProvider extends FabricTagsProvider.ItemTagsProvider {
    public LanternModItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries,
            LanternModBlockTagProvider blockTags) {
        super(output, registries, blockTags);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        copy(BlockItemTags.LANTERNS);
    }
}
