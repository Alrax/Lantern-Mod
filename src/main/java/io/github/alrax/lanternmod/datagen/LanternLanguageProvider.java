package io.github.alrax.lanternmod.datagen;

import java.util.Arrays;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

import io.github.alrax.lanternmod.block.LanternVariant;
import io.github.alrax.lanternmod.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;

public class LanternLanguageProvider extends FabricLanguageProvider {
    public LanternLanguageProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider registries, TranslationBuilder translations) {
        for (LanternVariant variant : ModBlocks.lanternVariants()) {
            translations.add(variant.block(), displayName(variant.block()));
        }
        translations.add(LanternAdvancementProvider.FIRST_COLORED.toLanguageKey("advancements", "title"),
                "A colorful one !");
        translations.add(LanternAdvancementProvider.FIRST_COLORED.toLanguageKey("advancements", "description"),
                "Obtain any colored lantern.");
        translations.add(LanternAdvancementProvider.FIRST_TINTED.toLanguageKey("advancements", "title"),
                "A shady one !");
        translations.add(LanternAdvancementProvider.FIRST_TINTED.toLanguageKey("advancements", "description"),
                "Obtain any tinted lantern.");
    }

    private static String displayName(Block block) {
        return Arrays.stream(BuiltInRegistries.BLOCK.getKey(block).getPath().split("_"))
                .map(word -> Character.toUpperCase(word.charAt(0)) + word.substring(1))
                .collect(Collectors.joining(" "));
    }
}
