package foo.pyxilss.customChiseledBookShelf;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.FastColor.ARGB32;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.PotionContents;
import org.joml.Vector3f;

public class TintProvider {
    public static Vector3f getTint(ItemStack item) {
        switch (BuiltInRegistries.ITEM.getKey(item.getItem()).toString()) {
            case "minecraft:lingering_potion":
            case "minecraft:splash_potion":
            case "minecraft:potion": {
                PotionContents contents = item.get(DataComponents.POTION_CONTENTS);
                int color = contents.getColor();
                return new Vector3f(ARGB32.red(color) / 255f, ARGB32.green(color) / 255f, ARGB32.blue(color) / 255f);
            }

            //fuck candles
            case "minecraft:candle": return new Vector3f(0.98f, 0.88f, 0.66f);
            case "minecraft:orange_candle": return new Vector3f(0.97f, 0.5f, 0.11f);
            case "minecraft:magenta_candle": return new Vector3f(0.78f, 0.31f, 0.74f);
            case "minecraft:light_blue_candle": return new Vector3f(0.22f, 0.70f, 0.85f);
            case "minecraft:yellow_candle": return new Vector3f(1f, 0.85f, 0.24f);
            case "minecraft:lime_candle": return new Vector3f(0.5f, 0.78f, 0.12f);
            case "minecraft:pink_candle": return new Vector3f(0.95f, 0.55f, 0.66f);
            case "minecraft:gray_candle": return new Vector3f(0.28f, 0.31f, 0.32f);
            case "minecraft:light_gray_candle": return new Vector3f(0.62f, 0.62f, 0.59f);
            case "minecraft:cyan_candle": return new Vector3f(0.08f, 0.61f, 0.61f);
            case "minecraft:purple_candle": return new Vector3f(0.54f, 0.20f, 0.72f);
            case "minecraft:blue_candle": return new Vector3f(0.24f, 0.26f, 0.66f);
            case "minecraft:brown_candle": return new Vector3f(0.51f, 0.33f, 0.19f);
            case "minecraft:green_candle": return new Vector3f(0.37f, 0.49f, 0.08f);
            case "minecraft:red_candle": return new Vector3f(0.69f, 0.18f, 0.15f);
            case "minecraft:black_candle": return new Vector3f(0.11f, 0.11f, 0.13f);

            default: return new Vector3f(1f,1f,1f);
        }
    }
}
