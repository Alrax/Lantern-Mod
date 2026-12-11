package com.example.name.modid;

import com.example.name.modid.datagen.LanternModAdvancementProvider;
import com.example.name.modid.datagen.LanternModBlockTagProvider;
import com.example.name.modid.datagen.LanternModItemTagProvider;
import com.example.name.modid.datagen.LanternModLanguageProvider;
import com.example.name.modid.datagen.LanternModLootTableProvider;
import com.example.name.modid.datagen.LanternModModelProvider;
import com.example.name.modid.datagen.LanternModRecipeProvider;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class LanternModDataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
        pack.addProvider(LanternModRecipeProvider::new);
        LanternModBlockTagProvider blockTags = pack.addProvider(LanternModBlockTagProvider::new);
        pack.addProvider((output, registries) -> new LanternModItemTagProvider(output, registries, blockTags));
        pack.addProvider(LanternModLootTableProvider::new);
        pack.addProvider(LanternModModelProvider::new);
        pack.addProvider(LanternModLanguageProvider::new);
        pack.addProvider(LanternModAdvancementProvider::new);
    }
}
