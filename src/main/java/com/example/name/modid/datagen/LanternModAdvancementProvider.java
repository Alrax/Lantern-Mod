package com.example.name.modid.datagen;

import java.util.List;
import java.util.function.Consumer;

import com.example.name.modid.LanternMod;
import com.example.name.modid.block.Lantern;
import com.example.name.modid.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancement.Advancement;
import net.minecraft.advancement.AdvancementEntry;
import net.minecraft.advancement.AdvancementFrame;
import net.minecraft.advancement.criterion.InventoryChangedCriterion;
import net.minecraft.predicate.item.ItemPredicate;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class LanternModAdvancementProvider extends FabricAdvancementProvider {
    static final Identifier FIRST_COLORED = new Identifier(LanternMod.MOD_ID, "first_colored_lantern");
    static final Identifier FIRST_TINTED = new Identifier(LanternMod.MOD_ID, "first_tinted_lantern");

    public LanternModAdvancementProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateAdvancement(Consumer<AdvancementEntry> consumer) {
        List<ModBlocks.LanternPair> pairs = ModBlocks.lanternPairs();
        Lantern[] colored = pairs.stream().map(ModBlocks.LanternPair::colored).toArray(Lantern[]::new);
        Lantern[] tinted = pairs.stream().map(ModBlocks.LanternPair::tinted).toArray(Lantern[]::new);

        AdvancementEntry firstColored = Advancement.Builder.createUntelemetered()
                .display(colored[0],
                        Text.translatable(FIRST_COLORED.toTranslationKey("advancements", "title")),
                        Text.translatable(FIRST_COLORED.toTranslationKey("advancements", "description")),
                        new Identifier("textures/gui/advancements/backgrounds/stone.png"),
                        AdvancementFrame.TASK, true, false, false)
                .criterion("has_colored_lantern",
                        InventoryChangedCriterion.Conditions.items(ItemPredicate.Builder.create().items(colored)))
                .build(FIRST_COLORED);
        consumer.accept(firstColored);

        consumer.accept(Advancement.Builder.createUntelemetered()
                .parent(firstColored)
                .display(tinted[0],
                        Text.translatable(FIRST_TINTED.toTranslationKey("advancements", "title")),
                        Text.translatable(FIRST_TINTED.toTranslationKey("advancements", "description")),
                        null, AdvancementFrame.TASK, true, false, false)
                .criterion("has_tinted_lantern",
                        InventoryChangedCriterion.Conditions.items(ItemPredicate.Builder.create().items(tinted)))
                .build(FIRST_TINTED));
    }
}
