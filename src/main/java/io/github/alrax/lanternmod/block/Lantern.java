package io.github.alrax.lanternmod.block;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class Lantern extends LanternBlock {
    private final DyeColor color;
    private final boolean tinted;

    public Lantern(ResourceKey<Block> key, DyeColor color, boolean tinted) {
        super(BlockBehaviour.Properties.ofFullCopy(Blocks.SOUL_LANTERN)
                .setId(key)
                .lightLevel(state -> tinted ? 12 : 15));
        this.color = color;
        this.tinted = tinted;
    }

    public DyeColor getColor() {
        return color;
    }

    public boolean isTinted() {
        return tinted;
    }
}
