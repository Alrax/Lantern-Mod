package io.github.alrax.lanternmod;

import io.github.alrax.lanternmod.datagen.LanternAdvancementProvider;
import io.github.alrax.lanternmod.datagen.LanternBlockTagProvider;
import io.github.alrax.lanternmod.datagen.LanternItemTagProvider;
import io.github.alrax.lanternmod.datagen.LanternLanguageProvider;
import io.github.alrax.lanternmod.datagen.LanternLootTableProvider;
import io.github.alrax.lanternmod.datagen.LanternModelProvider;
import io.github.alrax.lanternmod.datagen.LanternRecipeProvider;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class LanternModDataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
        pack.addProvider(LanternRecipeProvider::new);
        LanternBlockTagProvider blockTags = pack.addProvider(LanternBlockTagProvider::new);
        pack.addProvider((output, registries) -> new LanternItemTagProvider(output, registries, blockTags));
        pack.addProvider(LanternLootTableProvider::new);
        pack.addProvider(LanternModelProvider::new);
        pack.addProvider(LanternLanguageProvider::new);
        pack.addProvider(LanternAdvancementProvider::new);
    }
}
