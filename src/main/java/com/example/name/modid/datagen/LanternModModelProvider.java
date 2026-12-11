package com.example.name.modid.datagen;

import com.example.name.modid.block.Lantern;
import com.example.name.modid.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.BlockStateVariant;
import net.minecraft.data.client.BlockStateVariantMap;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;
import net.minecraft.data.client.TextureMap;
import net.minecraft.data.client.VariantSettings;
import net.minecraft.data.client.VariantsBlockStateSupplier;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Identifier;

public class LanternModModelProvider extends FabricModelProvider {
    public LanternModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator models) {
        for (ModBlocks.LanternPair pair : ModBlocks.lanternPairs()) {
            generateLantern(models, pair.colored());
            generateLantern(models, pair.tinted());
        }
    }

    private void generateLantern(BlockStateModelGenerator models, Lantern lantern) {
        TextureMap textures = TextureMap.lantern(lantern);
        Identifier standing = Models.TEMPLATE_LANTERN.upload(lantern, textures, models.modelCollector);
        Identifier hanging = standing.withPath(path -> path.replaceFirst("_lantern$", "_hanging_lantern"));
        Models.TEMPLATE_HANGING_LANTERN.upload(hanging, textures, models.modelCollector);

        models.blockStateCollector.accept(VariantsBlockStateSupplier.create(lantern)
                .coordinate(BlockStateVariantMap.create(Properties.HANGING)
                        .register(false, BlockStateVariant.create().put(VariantSettings.MODEL, standing))
                        .register(true, BlockStateVariant.create().put(VariantSettings.MODEL, hanging))));
    }

    @Override
    public void generateItemModels(ItemModelGenerator models) {
        for (ModBlocks.LanternPair pair : ModBlocks.lanternPairs()) {
            models.register(pair.colored().asItem(), Models.GENERATED);
            models.register(pair.tinted().asItem(), Models.GENERATED);
        }
    }
}
