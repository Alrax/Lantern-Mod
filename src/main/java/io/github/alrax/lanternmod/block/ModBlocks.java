package io.github.alrax.lanternmod.block;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import io.github.alrax.lanternmod.LanternMod;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModBlocks {
    private static final List<DyeColor> CREATIVE_TAB_ORDER = List.of(
            DyeColor.WHITE, DyeColor.LIGHT_GRAY, DyeColor.GRAY, DyeColor.BLACK,
            DyeColor.BROWN, DyeColor.RED, DyeColor.ORANGE, DyeColor.YELLOW,
            DyeColor.LIME, DyeColor.GREEN, DyeColor.CYAN, DyeColor.LIGHT_BLUE,
            DyeColor.BLUE, DyeColor.PURPLE, DyeColor.MAGENTA, DyeColor.PINK
    );
    private static final Map<DyeColor, LanternPair> LANTERNS_BY_COLOR = registerLanterns();

    public record LanternPair(Lantern colored, Lantern tinted) {}

    public static List<LanternPair> lanternPairs() {
        return List.copyOf(LANTERNS_BY_COLOR.values());
    }

    private static Map<DyeColor, LanternPair> registerLanterns() {
        Map<DyeColor, LanternPair> lanterns = new EnumMap<>(DyeColor.class);
        for (DyeColor color : DyeColor.values()) {
            Lantern colored = registerLantern(color, false);
            Lantern tinted = registerLantern(color, true);
            lanterns.put(color, new LanternPair(colored, tinted));
        }
        return lanterns;
    }

    private static Lantern registerLantern(DyeColor color, boolean tinted) {
        String colorName = color.getName();
        String prefix = tinted ? "tinted_" : "";
        Identifier id = Identifier.fromNamespaceAndPath(LanternMod.MOD_ID, prefix + colorName + "_lantern");
        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, id);
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, id);

        Lantern lantern = Registry.register(BuiltInRegistries.BLOCK, blockKey, new Lantern(blockKey, color, tinted));
        Item.Properties itemProperties = new Item.Properties().setId(itemKey).useBlockDescriptionPrefix();
        Registry.register(BuiltInRegistries.ITEM, itemKey, new BlockItem(lantern, itemProperties));
        return lantern;
    }

    public static void registerModBlocks() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(output -> {
            for (DyeColor color : CREATIVE_TAB_ORDER) {
                output.accept(LANTERNS_BY_COLOR.get(color).colored());
            }
            for (DyeColor color : CREATIVE_TAB_ORDER) {
                output.accept(LANTERNS_BY_COLOR.get(color).tinted());
            }
        });
    }
}
