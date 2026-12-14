package io.github.alrax.lanternmod;

import io.github.alrax.lanternmod.datagen.LanternModAdvancementProvider;
import io.github.alrax.lanternmod.datagen.LanternModBlockTagProvider;
import io.github.alrax.lanternmod.datagen.LanternModItemTagProvider;
import io.github.alrax.lanternmod.datagen.LanternModLanguageProvider;
import io.github.alrax.lanternmod.datagen.LanternModLootTableProvider;
import io.github.alrax.lanternmod.datagen.LanternModModelProvider;
import io.github.alrax.lanternmod.datagen.LanternModRecipeProvider;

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
