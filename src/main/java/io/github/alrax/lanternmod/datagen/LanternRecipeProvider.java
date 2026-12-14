package io.github.alrax.lanternmod.datagen;

import java.util.concurrent.CompletableFuture;

import io.github.alrax.lanternmod.LanternMod;
import io.github.alrax.lanternmod.block.LanternVariant;
import io.github.alrax.lanternmod.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;

public class LanternRecipeProvider extends FabricRecipeProvider {
    public LanternRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries,
            BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                for (LanternVariant variant : ModBlocks.lanternVariants()) {
                    String base = getItemName(variant.base());
                    if (variant.tinted()) {
                        offerLantern(variant.block(), variant.coloredBlock(), Items.TINTED_GLASS,
                                LanternMod.id("tinted_" + base).toString());
                    } else {
                        offerLantern(variant.block(), variant.base(), Items.STAINED_GLASS.pick(variant.color()),
                                LanternMod.id("colored_" + base).toString());
                    }
                }
            }

            private void offerLantern(Block result, ItemLike center, Item glass, String group) {
                shaped(RecipeCategory.DECORATIONS, result)
                        .pattern(" # ")
                        .pattern("#!#")
                        .pattern(" # ")
                        .define('#', glass)
                        .define('!', center)
                        .group(group)
                        .unlockedBy(getHasName(center), has(center))
                        .save(output, getItemName(result) + "_recipe");
            }
        };
    }
}
