package io.github.alrax.lanternmod.block;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import io.github.alrax.lanternmod.LanternMod;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.registry.OxidizableBlocksRegistry;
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
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.WeatheringCopperCollection;
import net.minecraft.world.level.block.WeatheringLanternBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class ModBlocks {
    // Matches the color order in vanilla's creative inventory.
    private static final List<DyeColor> COLOR_ORDER = List.of(
            DyeColor.WHITE, DyeColor.LIGHT_GRAY, DyeColor.GRAY, DyeColor.BLACK,
            DyeColor.BROWN, DyeColor.RED, DyeColor.ORANGE, DyeColor.YELLOW,
            DyeColor.LIME, DyeColor.GREEN, DyeColor.CYAN, DyeColor.LIGHT_BLUE,
            DyeColor.BLUE, DyeColor.PURPLE, DyeColor.MAGENTA, DyeColor.PINK
    );
    private static final List<LanternVariant> VARIANTS = registerLanterns();

    public static List<LanternVariant> lanternVariants() {
        return VARIANTS;
    }

    private static List<LanternVariant> registerLanterns() {
        List<LanternVariant> variants = new ArrayList<>();
        for (DyeColor color : COLOR_ORDER) {
            String name = color.getName() + "_lantern";
            Block colored = register(name, LanternBlock::new, properties(Blocks.SOUL_LANTERN, false));
            Block tinted = register("tinted_" + name, LanternBlock::new, properties(Blocks.SOUL_LANTERN, true));
            addPair(variants, LanternVariant.colored(color, Blocks.SOUL_LANTERN, colored), tinted);
        }
        for (DyeColor color : COLOR_ORDER) {
            var colored = WeatheringCopperCollection.zipMap(Blocks.COPPER_LANTERN, registerCopper(color, false),
                    (base, block) -> LanternVariant.colored(color, base, block));
            WeatheringCopperCollection.zipApply(colored, registerCopper(color, true),
                    (coloredVariant, tintedBlock) -> addPair(variants, coloredVariant, tintedBlock));
        }
        return List.copyOf(variants);
    }

    private static void addPair(List<LanternVariant> variants, LanternVariant colored, Block tinted) {
        variants.add(colored);
        variants.add(colored.withTintedBlock(tinted));
    }

    private static WeatheringCopperCollection<Block> registerCopper(DyeColor color, boolean tinted) {
        String prefix = (tinted ? "tinted_" : "") + color.getName() + "_";
        var unwaxedNames = WeatheringCopperCollection.PREFIXES.weathering()
                .map(stage -> prefix + stage + "copper_lantern");
        var names = new WeatheringCopperCollection<>(unwaxedNames, unwaxedNames.map(name -> "waxed_" + name));
        var blocks = WeatheringCopperCollection.registerBlocks(names, ModBlocks::register,
                (stage, properties) -> new LanternBlock(properties), WeatheringLanternBlock::new,
                stage -> properties(Blocks.COPPER_LANTERN.weathering().unaffected(), tinted));
        OxidizableBlocksRegistry.registerWeatheringCopperBlocks(blocks);
        return blocks;
    }

    private static BlockBehaviour.Properties properties(Block base, boolean tinted) {
        return BlockBehaviour.Properties.ofFullCopy(base).lightLevel(state -> tinted ? 12 : 15);
    }

    private static Block register(String name, Function<BlockBehaviour.Properties, Block> factory,
                                  BlockBehaviour.Properties properties) {
        Identifier id = LanternMod.id(name);
        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, id);
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, id);
        Block block = Registry.register(BuiltInRegistries.BLOCK, blockKey, factory.apply(properties.setId(blockKey)));
        Item.Properties itemProperties = new Item.Properties().setId(itemKey).useBlockDescriptionPrefix();
        Registry.register(BuiltInRegistries.ITEM, itemKey, new BlockItem(block, itemProperties));
        return block;
    }

    public static void initialize() {
        Map<Block, List<LanternVariant>> byBase = new LinkedHashMap<>();
        for (LanternVariant variant : VARIANTS) {
            byBase.computeIfAbsent(variant.base(), base -> new ArrayList<>()).add(variant);
        }
        // Stable sorting keeps the dye order within each glass type.
        byBase.values().forEach(group -> group.sort(Comparator.comparing(LanternVariant::tinted)));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(output -> {
            for (var group : byBase.values()) {
                group.forEach(variant -> output.accept(variant.block()));
            }
        });
    }
}
