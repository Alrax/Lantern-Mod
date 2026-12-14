package io.github.alrax.lanternmod.datagen;

import java.util.concurrent.CompletableFuture;

import io.github.alrax.lanternmod.block.Lantern;
import io.github.alrax.lanternmod.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;

public class LanternModLootTableProvider extends FabricBlockLootSubProvider {
    public LanternModLootTableProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    public void generate() {
        for (ModBlocks.LanternPair pair : ModBlocks.lanternPairs()) {
            addLanternDrop(pair.colored());
            addLanternDrop(pair.tinted());
        }
    }

    private void addLanternDrop(Lantern lantern) {
        add(lantern, createSingleItemTable(lantern)
                .setRandomSequence(lantern.getLootTable().orElseThrow().identifier()));
    }
}
