package com.example.name.modid.datagen;

import java.util.concurrent.CompletableFuture;

import com.example.name.modid.LanternMod;
import com.example.name.modid.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class LanternModBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    static final Identifier LANTERNS_ID = new Identifier(LanternMod.MOD_ID, "lanterns");
    static final TagKey<Block> LANTERNS = TagKey.of(RegistryKeys.BLOCK, LANTERNS_ID);
    private static final TagKey<Block> NEEDS_WOOD_TOOL = TagKey.of(RegistryKeys.BLOCK, new Identifier("needs_wood_tool"));

    public LanternModBlockTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registries) {
        super(output, registries);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup registries) {
        var lanterns = getOrCreateTagBuilder(LANTERNS);
        for (ModBlocks.LanternPair pair : ModBlocks.lanternPairs()) {
            lanterns.add(pair.colored(), pair.tinted());
        }
        getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE).addTag(LANTERNS);
        getOrCreateTagBuilder(NEEDS_WOOD_TOOL).addTag(LANTERNS);
    }
}
