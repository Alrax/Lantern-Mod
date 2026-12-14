package io.github.alrax.lanternmod.datagen;

import io.github.alrax.lanternmod.block.LanternVariant;
import io.github.alrax.lanternmod.block.ModBlocks;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.world.item.HoneycombItem;
import net.minecraft.world.level.block.Block;

public class LanternModelProvider extends FabricModelProvider {
    public LanternModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators models) {
        for (LanternVariant variant : ModBlocks.lanternVariants()) {
            Block block = variant.block();
            if (HoneycombItem.WAX_OFF_BY_BLOCK.get().containsKey(block)) {
                continue;
            }

            Block waxed = HoneycombItem.WAXABLES.get().get(block);
            if (waxed == null) {
                models.createLantern(block);
            } else {
                models.createCopperLantern(block, waxed);
            }
        }
    }

    @Override
    public void generateItemModels(ItemModelGenerators models) {
        // Vanilla's lantern generators also create the item models.
    }
}
