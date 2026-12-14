package io.github.alrax.lanternmod.datagen;

import java.util.concurrent.CompletableFuture;

import io.github.alrax.lanternmod.block.Lantern;
import io.github.alrax.lanternmod.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;

public class LanternModRecipeProvider extends FabricRecipeProvider {
    public LanternModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries,
            BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                for (ModBlocks.LanternPair pair : ModBlocks.lanternPairs()) {
                    Identifier glassId = Identifier.withDefaultNamespace(pair.colored().getColor().getName() + "_stained_glass");
                    Item stainedGlass = BuiltInRegistries.ITEM.getOptional(glassId)
                            .orElseThrow(() -> new IllegalStateException("Missing recipe item: " + glassId));
                    offerLantern(pair.colored(), Items.SOUL_LANTERN, stainedGlass, "colored-lanterns:colored_lanterns");
                    offerLantern(pair.tinted(), pair.colored(), Items.TINTED_GLASS, "colored-lanterns:tinted_lanterns");
                }
            }

            private void offerLantern(Lantern result, ItemLike center, Item glass, String group) {
                Identifier recipeId = BuiltInRegistries.BLOCK.getKey(result).withSuffix("_recipe");
                shaped(RecipeCategory.MISC, result)
                        .pattern(" # ")
                        .pattern("#!#")
                        .pattern(" # ")
                        .define('#', glass)
                        .define('!', center)
                        .group(group)
                        .unlockedBy(getHasName(center), has(center))
                        .save(output, ResourceKey.create(Registries.RECIPE, recipeId));
            }
        };
    }

    @Override
    public String getName() {
        return "Lantern recipes";
    }
}
