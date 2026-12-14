package io.github.alrax.lanternmod.block;

import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;

// Each variant points to the colored lantern with the same base, dye and wax state.
public record LanternVariant(DyeColor color, Block base, Block block, Block coloredBlock) {
    static LanternVariant colored(DyeColor color, Block base, Block block) {
        return new LanternVariant(color, base, block, block);
    }

    LanternVariant withTintedBlock(Block tintedBlock) {
        return new LanternVariant(color, base, tintedBlock, coloredBlock);
    }

    public boolean tinted() {
        return block != coloredBlock;
    }
}
