package io.github.alrax.lanternmod.datagen;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

import io.github.alrax.lanternmod.LanternMod;
import io.github.alrax.lanternmod.block.LanternVariant;
import io.github.alrax.lanternmod.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class LanternAdvancementProvider extends FabricAdvancementProvider {
    static final Identifier FIRST_COLORED = LanternMod.id("first_colored_lantern");
    static final Identifier FIRST_TINTED = LanternMod.id("first_tinted_lantern");

    public LanternAdvancementProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    public void generateAdvancement(HolderLookup.Provider registries, Consumer<AdvancementHolder> consumer) {
        List<LanternVariant> variants = ModBlocks.lanternVariants();
        LanternVariant tintedRed = variants.stream()
                .filter(variant -> variant.color() == DyeColor.RED
                        && variant.base() == Blocks.SOUL_LANTERN
                        && variant.tinted())
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Missing tinted red soul lantern for advancement icons"));
        Block[] colored = variants.stream().filter(variant -> !variant.tinted())
                .map(LanternVariant::block).toArray(Block[]::new);
        Block[] tinted = variants.stream().filter(LanternVariant::tinted)
                .map(LanternVariant::block).toArray(Block[]::new);
        var items = registries.lookupOrThrow(Registries.ITEM);

        AdvancementHolder firstColored = new Advancement.Builder()
                .rootDisplay(tintedRed.coloredBlock().asItem(),
                        Component.translatable(FIRST_COLORED.toLanguageKey("advancements", "title")),
                        Component.translatable(FIRST_COLORED.toLanguageKey("advancements", "description")),
                        Identifier.withDefaultNamespace("gui/advancements/backgrounds/stone"),
                        AdvancementType.TASK, true, false, false)
                .addCriterion("has_colored_lantern",
                        InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items, colored)))
                .build(FIRST_COLORED);
        consumer.accept(firstColored);

        consumer.accept(new Advancement.Builder()
                .parent(firstColored)
                .display(tintedRed.block().asItem(),
                        Component.translatable(FIRST_TINTED.toLanguageKey("advancements", "title")),
                        Component.translatable(FIRST_TINTED.toLanguageKey("advancements", "description")),
                        AdvancementType.TASK, true, false, false)
                .addCriterion("has_tinted_lantern",
                        InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items, tinted)))
                .build(FIRST_TINTED));
    }
}
