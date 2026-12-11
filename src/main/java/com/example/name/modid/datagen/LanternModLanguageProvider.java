package com.example.name.modid.datagen;

import java.util.Arrays;
import java.util.stream.Collectors;

import com.example.name.modid.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;

public class LanternModLanguageProvider extends FabricLanguageProvider {
    public LanternModLanguageProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateTranslations(TranslationBuilder translations) {
        for (ModBlocks.LanternPair pair : ModBlocks.lanternPairs()) {
            String colorName = Arrays.stream(pair.colored().getColor().getName().split("_"))
                    .map(word -> Character.toUpperCase(word.charAt(0)) + word.substring(1))
                    .collect(Collectors.joining(" "));
            translations.add(pair.colored(), colorName + " Lantern");
            translations.add(pair.tinted(), "Tinted " + colorName + " Lantern");
        }
        translations.add(LanternModAdvancementProvider.FIRST_COLORED.toTranslationKey("advancements", "title"),
                "A colorful one !");
        translations.add(LanternModAdvancementProvider.FIRST_COLORED.toTranslationKey("advancements", "description"),
                "Obtain any colored lantern.");
        translations.add(LanternModAdvancementProvider.FIRST_TINTED.toTranslationKey("advancements", "title"),
                "A shady one !");
        translations.add(LanternModAdvancementProvider.FIRST_TINTED.toTranslationKey("advancements", "description"),
                "Obtain any tinted lantern.");
    }
}
