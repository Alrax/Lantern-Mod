package com.example.name.modid.datagen;

import com.example.name.modid.block.Lantern;
import com.example.name.modid.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

public class LanternModRecipeProvider extends FabricRecipeProvider {
    public LanternModRecipeProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void buildRecipes(RecipeOutput exporter) {
        for (ModBlocks.LanternPair pair : ModBlocks.lanternPairs()) {
            DyeColor color = pair.colored().getColor();
            ResourceLocation stainedGlass = new ResourceLocation("minecraft", color.getName() + "_stained_glass");
            offerColoredLantern(exporter, pair.colored(), requireItem(stainedGlass));
            offerTintedLantern(exporter, pair.tinted(), pair.colored());
        }
    }

    private void offerColoredLantern(RecipeOutput exporter, Lantern output, Item stainedGlass) {
        offerLantern(exporter, output, Items.SOUL_LANTERN, stainedGlass, "lantern-mod:colored_lanterns");
    }

    private void offerTintedLantern(RecipeOutput exporter, Lantern output, Lantern coloredLantern) {
        offerLantern(exporter, output, coloredLantern, Items.TINTED_GLASS, "lantern-mod:tinted_lanterns");
    }

    private void offerLantern(RecipeOutput exporter, Lantern output, ItemLike center, Item glass, String group) {
        ResourceLocation id = BuiltInRegistries.BLOCK.getKey(output);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, output)
                .pattern(" # ")
                .pattern("#!#")
                .pattern(" # ")
                .define('#', glass)
                .define('!', center)
                .group(group)
                .unlockedBy(getHasName(center), has(center))
                .save(exporter, new ResourceLocation(id.getNamespace(), id.getPath() + "_recipe"));
    }

    private Item requireItem(ResourceLocation id) {
        return BuiltInRegistries.ITEM.getOptional(id)
                .orElseThrow(() -> new IllegalStateException("Missing recipe item: " + id));
    }
}
