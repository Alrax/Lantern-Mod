package io.github.alrax.lanternmod.datagen;

import java.util.Arrays;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

import io.github.alrax.lanternmod.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

public class LanternModLanguageProvider extends FabricLanguageProvider {
    public LanternModLanguageProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider registries, TranslationBuilder translations) {
        for (ModBlocks.LanternPair pair : ModBlocks.lanternPairs()) {
            String colorName = Arrays.stream(pair.colored().getColor().getName().split("_"))
                    .map(word -> Character.toUpperCase(word.charAt(0)) + word.substring(1))
                    .collect(Collectors.joining(" "));
            translations.add(pair.colored(), colorName + " Lantern");
            translations.add(pair.tinted(), "Tinted " + colorName + " Lantern");
        }
        translations.add(LanternModAdvancementProvider.FIRST_COLORED.toLanguageKey("advancements", "title"),
                "A colorful one !");
        translations.add(LanternModAdvancementProvider.FIRST_COLORED.toLanguageKey("advancements", "description"),
                "Obtain any colored lantern.");
        translations.add(LanternModAdvancementProvider.FIRST_TINTED.toLanguageKey("advancements", "title"),
                "A shady one !");
        translations.add(LanternModAdvancementProvider.FIRST_TINTED.toLanguageKey("advancements", "description"),
                "Obtain any tinted lantern.");
    }
}
