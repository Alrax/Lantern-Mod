package com.example.name.modid.datagen;

import com.example.name.modid.block.Lantern;
import com.example.name.modid.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;

public class LanternModLootTableProvider extends FabricBlockLootTableProvider {
    public LanternModLootTableProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generate() {
        for (ModBlocks.LanternPair pair : ModBlocks.lanternPairs()) {
            addLanternDrop(pair.colored());
            addLanternDrop(pair.tinted());
        }
    }

    private void addLanternDrop(Lantern lantern) {
        addDrop(lantern, drops(lantern).randomSequenceId(lantern.getLootTableId()));
    }
}
