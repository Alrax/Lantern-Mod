package io.github.alrax.lanternmod;


import io.github.alrax.lanternmod.block.ModBlocks;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

public class LanternMod implements ModInitializer {
    public static final String MOD_ID = "colored-lanterns";

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        ModBlocks.initialize();
    }
}
