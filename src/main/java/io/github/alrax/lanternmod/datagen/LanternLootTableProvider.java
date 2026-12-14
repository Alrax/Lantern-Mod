package io.github.alrax.lanternmod.datagen;

import java.util.concurrent.CompletableFuture;

import io.github.alrax.lanternmod.block.LanternVariant;
import io.github.alrax.lanternmod.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.block.Block;

public class LanternLootTableProvider extends FabricBlockLootSubProvider {
    public LanternLootTableProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    public void generate() {
        for (LanternVariant variant : ModBlocks.lanternVariants()) {
            addLanternDrop(variant.block());
        }
    }

    private void addLanternDrop(Block lantern) {
        add(lantern, createSingleItemTable(lantern)
                .setRandomSequence(lantern.getLootTable().orElseThrow().identifier()));
    }
}
