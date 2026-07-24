package foo.pyxilss;


import foo.pyxilss.shelf.EmissiveProvider;
import foo.pyxilss.shelf.ShelfItem;
import foo.pyxilss.shelf.TintProvider;
import foo.pyxilss.shelf.impl.*;
import foo.pyxilss.util.ResourceKeyProvider;
import foo.pyxilss.util.ShelvedItemTags;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.FastColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.block.CopperBulbBlock;
import net.minecraft.world.level.block.RedstoneLampBlock;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import org.joml.Vector3f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;

public final class Shelved {
    public static final String MOD_ID = "shelved";

    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static IntegerProperty LIGHT_LEVEL = IntegerProperty.create("light", 0, 15);

    private static final ArrayList<TagShelfItem> shelfItems = new ArrayList<>();

    public static final IsolatedShelfItem emptyShelfItem = new IsolatedShelfItem(ResourceKeyProvider.getModelLocation("empty"));
    public static final IsolatedShelfItem unknownShelfItem = new IsolatedShelfItem(ResourceKeyProvider.getModelLocation("unknown"));

    public static void init() {
        //registerShelfItem(emptyShelfItem);
        //registerShelfItem(unknownShelfItem);
        //books
        registerShelfItem(new TagShelfItem(ResourceKeyProvider.getModelLocation("book"), ShelvedItemTags.SHELF_BOOK));
        registerShelfItem(new TagShelfItem(ResourceKeyProvider.getModelLocation("book_and_quill"), ShelvedItemTags.SHELF_BOOK_AND_QUILL));
        registerShelfItem(new OverlayShelfItem(ResourceKeyProvider.getModelLocation("empty"), ShelvedItemTags.SHELF_ENCHANTED_BOOK, ResourceKeyProvider.getOverlayLocation("enchanted_book"), true));
        //mob heads
        registerShelfItem(new TagShelfItem(ResourceKeyProvider.getModelLocation("creeper_head"), ShelvedItemTags.SHELF_CREEPER_HEAD));
        registerShelfItem(new TagShelfItem(ResourceKeyProvider.getModelLocation("skeleton_skull"), ShelvedItemTags.SHELF_SKELETON_SKULL));
        registerShelfItem(new TagShelfItem(ResourceKeyProvider.getModelLocation("wither_skull"), ShelvedItemTags.SHELF_WITHER_SKULL));
        registerShelfItem(new TagShelfItem(ResourceKeyProvider.getModelLocation("zombie_head"), ShelvedItemTags.SHELF_ZOMBIE_HEAD));
        //bottle & potion
        registerShelfItem(new TagShelfItem(ResourceKeyProvider.getModelLocation("bottle"), ShelvedItemTags.SHELF_BOTTLE));
        registerShelfItem(new OverlayShelfItem(ResourceKeyProvider.getModelLocation("potion"), ShelvedItemTags.SHELF_POTION, ResourceKeyProvider.getOverlayLocation("potion")));
        registerShelfItem(new OverlayShelfItem(ResourceKeyProvider.getModelLocation("splash_potion"), ShelvedItemTags.SHELF_SPLASH_POTION, ResourceKeyProvider.getOverlayLocation("potion")));
        registerShelfItem(new OverlayShelfItem(ResourceKeyProvider.getModelLocation("lingering_potion"), ShelvedItemTags.SHELF_LINGERING_POTION, ResourceKeyProvider.getOverlayLocation("potion")));
        registerShelfItem(new OverlayShelfItem(ResourceKeyProvider.getModelLocation("empty"), ShelvedItemTags.SHELF_XP_BOTTLE, ResourceKeyProvider.getOverlayLocation("xp_bottle"), true));

        //misc
        registerShelfItem(new TagShelfItem(ResourceKeyProvider.getModelLocation("ender_pearl"), ShelvedItemTags.SHELF_ENDER_PEARL));
        registerShelfItem(new TagShelfItem(ResourceKeyProvider.getModelLocation("eye_of_ender"), ShelvedItemTags.SHELF_EYE_OF_ENDER));
        registerShelfItem(new OverlayShelfItem(ResourceKeyProvider.getModelLocation("candle"), ItemTags.CANDLES, ResourceKeyProvider.getOverlayLocation("candle")));

        registerShelfItem(new LayeredShelfItem(ResourceKeyProvider.getModelLocation("empty"), ShelvedItemTags.LANTERNS,
                new ShelfItemLayer(ResourceKeyProvider.getOverlayLocation("lantern_metal")),
                new ShelfItemLayer(ResourceKeyProvider.getOverlayLocation("lantern_light"))
        ));

        //tints
        TintProvider.registerTint(
                (ItemStack item) -> item.is(ShelvedItemTags.POTIONS),

                (ItemStack item) -> {
                    PotionContents contents = item.get(DataComponents.POTION_CONTENTS);
                    int color = contents.getColor();
                    return new Vector3f(FastColor.ARGB32.red(color) / 255f, FastColor.ARGB32.green(color) / 255f, FastColor.ARGB32.blue(color) / 255f);
                }
        );

        //ballright
        TintProvider.registerTint(
                (ItemStack item) -> item.is(ItemTags.CANDLES),

                (ItemStack item) -> {
                    switch (BuiltInRegistries.ITEM.getKey(item.getItem()).toString()) {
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

                        default: return new Vector3f(1f);
                    }
                }
        );

        //lantern
        TintProvider.registerLayeredTint(
                (ItemStack item) -> item.is(ShelvedItemTags.LANTERNS),

                (ItemStack item, int slotIndex) -> {
                    if (slotIndex == 0) {
                        return new Vector3f(0.21f, 0.24f, 0.36f);
                    }

                    if (item.is(Items.SOUL_LANTERN)) {
                        return new Vector3f(0.57f, 0.92f, 1f);
                    }

                    return new Vector3f(1f, 0.80f, 0.44f);
                }
        );

        //emissive
        //lantern
        EmissiveProvider.registerEmitter(
                (ItemStack item) -> {
                    if (item.is(Items.LANTERN)) {return Optional.of(3);}
                    if (item.is(Items.SOUL_LANTERN)) {return Optional.of(2);}
                    return Optional.empty();
                }
        );
    }

    public static void registerShelfItem(TagShelfItem item) {
        shelfItems.add(item);
    }

    public static Optional<? extends ShelfItem> getShelfItemFromTag(TagKey<Item> tag) {
        for (TagShelfItem item : shelfItems) {
            if (item.getTag().equals(tag)) {
                return Optional.of(item);
            }
        }
        return Optional.empty();
    }

    public static Optional<? extends ShelfItem> getShelfItem(ItemStack item) {
        if (item.isEmpty()) {
            return Optional.of(emptyShelfItem);
        }

        Iterator<TagKey<Item>> iterator = item.getTags().iterator();

        while (iterator.hasNext()) {
            TagKey<Item> tag = iterator.next();
            Optional<? extends ShelfItem> shelfItem = getShelfItemFromTag(tag);

            if (shelfItem.isPresent()) {
                return shelfItem;
            }
        }

        return Optional.empty();
    }

    public static Collection<TagShelfItem> getShelfItems() {
        return (Collection<TagShelfItem>) shelfItems.clone();
    }

}
