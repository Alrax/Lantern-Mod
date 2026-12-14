package io.github.alrax.lanternmod.datagen;

import io.github.alrax.lanternmod.block.Lantern;
import io.github.alrax.lanternmod.block.ModBlocks;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

public class LanternModModelProvider extends FabricModelProvider {
    public LanternModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators models) {
        for (ModBlocks.LanternPair pair : ModBlocks.lanternPairs()) {
            generateLantern(models, pair.colored());
            generateLantern(models, pair.tinted());
        }
    }

    private void generateLantern(BlockModelGenerators models, Lantern lantern) {
        TextureMapping textures = TextureMapping.lantern(lantern);
        Identifier standing = ModelTemplates.LANTERN.create(lantern, textures, models.modelOutput);
        Identifier hanging = standing.withPath(path -> path.replaceFirst("_lantern$", "_hanging_lantern"));
        ModelTemplates.HANGING_LANTERN.create(hanging, textures, models.modelOutput);

        models.blockStateOutput.accept(MultiVariantGenerator.dispatch(lantern)
                .with(PropertyDispatch.initial(BlockStateProperties.HANGING)
                        .select(false, BlockModelGenerators.plainVariant(standing))
                        .select(true, BlockModelGenerators.plainVariant(hanging))));
    }

    @Override
    public void generateItemModels(ItemModelGenerators models) {
        for (ModBlocks.LanternPair pair : ModBlocks.lanternPairs()) {
            models.generateFlatItem(pair.colored().asItem(), ModelTemplates.FLAT_ITEM);
            models.generateFlatItem(pair.tinted().asItem(), ModelTemplates.FLAT_ITEM);
        }
    }
}
