package com.example.name.modid.block;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import com.example.name.modid.LanternMod;


import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;


public class ModBlocks {
    private static final Map<DyeColor, LanternPair> LANTERNS_BY_COLOR = registerLanterns();

    public static final Block RED_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.RED).colored();
    public static final Block YELLOW_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.YELLOW).colored();
    public static final Block GREEN_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.GREEN).colored();
    public static final Block ORANGE_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.ORANGE).colored();
    public static final Block LIME_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.LIME).colored();
    public static final Block CYAN_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.CYAN).colored();
    public static final Block BLUE_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.BLUE).colored();
    public static final Block LIGHT_BLUE_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.LIGHT_BLUE).colored();
    public static final Block PURPLE_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.PURPLE).colored();
    public static final Block MAGENTA_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.MAGENTA).colored();
    public static final Block PINK_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.PINK).colored();
    public static final Block BROWN_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.BROWN).colored();
    public static final Block BLACK_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.BLACK).colored();
    public static final Block DARK_GRAY_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.GRAY).colored();
    public static final Block LIGHT_GRAY_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.LIGHT_GRAY).colored();
    public static final Block WHITE = LANTERNS_BY_COLOR.get(DyeColor.WHITE).colored();

    public static final Block TINTED_RED_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.RED).tinted();
    public static final Block TINTED_YELLOW_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.YELLOW).tinted();
    public static final Block TINTED_GREEN_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.GREEN).tinted();
    public static final Block TINTED_ORANGE_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.ORANGE).tinted();
    public static final Block TINTED_LIME_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.LIME).tinted();
    public static final Block TINTED_CYAN_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.CYAN).tinted();
    public static final Block TINTED_BLUE_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.BLUE).tinted();
    public static final Block TINTED_LIGHT_BLUE_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.LIGHT_BLUE).tinted();
    public static final Block TINTED_PURPLE_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.PURPLE).tinted();
    public static final Block TINTED_MAGENTA_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.MAGENTA).tinted();
    public static final Block TINTED_PINK_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.PINK).tinted();
    public static final Block TINTED_BROWN_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.BROWN).tinted();
    public static final Block TINTED_BLACK_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.BLACK).tinted();
    public static final Block TINTED_DARK_GRAY_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.GRAY).tinted();
    public static final Block TINTED_LIGHT_GRAY_LANTERN = LANTERNS_BY_COLOR.get(DyeColor.LIGHT_GRAY).tinted();
    public static final Block TINTED_WHITE = LANTERNS_BY_COLOR.get(DyeColor.WHITE).tinted();

    public record LanternPair(Lantern colored, Lantern tinted) {}

    public static List<LanternPair> lanternPairs() {
        return List.copyOf(LANTERNS_BY_COLOR.values());
    }

    private static Map<DyeColor, LanternPair> registerLanterns() {
        Map<DyeColor, LanternPair> lanterns = new EnumMap<>(DyeColor.class);
        for (DyeColor color : DyeColor.values()) {
            Lantern colored = registerLantern(new Lantern(color, false));
            Lantern tinted = registerLantern(new Lantern(color, true));
            lanterns.put(color, new LanternPair(colored, tinted));
        }
        return lanterns;
    }

    private static Lantern registerLantern(Lantern lantern) {
        DyeColor color = lantern.getColor();
        String colorName = color == DyeColor.GRAY ? "dark_gray" : color.getName();
        String prefix = lantern.isTinted() ? "tinted_" : "";
        ResourceLocation id = new ResourceLocation(LanternMod.MOD_ID, prefix + colorName + "_lantern");
        Registry.register(BuiltInRegistries.ITEM, id, new BlockItem(lantern, new Item.Properties()));
        return Registry.register(BuiltInRegistries.BLOCK, id, lantern);
    }

    public static void registerModBlocks() {
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(ModBlocks::addItemsToCreativeTab);
        
    }

    private static void addItemsToCreativeTab(FabricItemGroupEntries entries){
        entries.accept(RED_LANTERN);
        entries.accept(ORANGE_LANTERN);
        entries.accept(YELLOW_LANTERN);
        entries.accept(GREEN_LANTERN);
        entries.accept(CYAN_LANTERN);
        entries.accept(LIME_LANTERN);
        entries.accept(LIGHT_BLUE_LANTERN);
        entries.accept(BLUE_LANTERN);
        entries.accept(PURPLE_LANTERN);
        entries.accept(MAGENTA_LANTERN);
        entries.accept(PINK_LANTERN);
        entries.accept(BROWN_LANTERN);
        entries.accept(BLACK_LANTERN);
        entries.accept(DARK_GRAY_LANTERN);
        entries.accept(LIGHT_GRAY_LANTERN);
        entries.accept(WHITE);
        entries.accept(TINTED_RED_LANTERN);
        entries.accept(TINTED_ORANGE_LANTERN);
        entries.accept(TINTED_YELLOW_LANTERN);
        entries.accept(TINTED_GREEN_LANTERN);
        entries.accept(TINTED_CYAN_LANTERN);
        entries.accept(TINTED_LIME_LANTERN);
        entries.accept(TINTED_LIGHT_BLUE_LANTERN);
        entries.accept(TINTED_BLUE_LANTERN);
        entries.accept(TINTED_PURPLE_LANTERN);
        entries.accept(TINTED_MAGENTA_LANTERN);
        entries.accept(TINTED_PINK_LANTERN);
        entries.accept(TINTED_BROWN_LANTERN);
        entries.accept(TINTED_BLACK_LANTERN);
        entries.accept(TINTED_DARK_GRAY_LANTERN);
        entries.accept(TINTED_LIGHT_GRAY_LANTERN);
        entries.accept(TINTED_WHITE);
    }
}
