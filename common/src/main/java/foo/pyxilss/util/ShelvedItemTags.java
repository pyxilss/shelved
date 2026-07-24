package foo.pyxilss.util;

import foo.pyxilss.Shelved;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ShelvedItemTags {
    public static final TagKey<Item> SHELVABLE = bind("shelvable");

    public static final TagKey<Item> SHELF_BOOK = bind("shelf/book");
    public static final TagKey<Item> SHELF_BOOK_AND_QUILL = bind("shelf/book_and_quill");
    public static final TagKey<Item> SHELF_ENCHANTED_BOOK = bind("shelf/enchanted_book");

    public static final TagKey<Item> SHELF_CREEPER_HEAD = bind("shelf/creeper_head");
    public static final TagKey<Item> SHELF_SKELETON_SKULL = bind("shelf/skeleton_skull");
    public static final TagKey<Item> SHELF_WITHER_SKULL = bind("shelf/wither_skull");
    public static final TagKey<Item> SHELF_ZOMBIE_HEAD = bind("shelf/zombie_head");

    public static final TagKey<Item> SHELF_BOTTLE = bind("shelf/bottle");
    public static final TagKey<Item> SHELF_POTION = bind("shelf/potion");
    public static final TagKey<Item> SHELF_SPLASH_POTION = bind("shelf/splash_potion");
    public static final TagKey<Item> SHELF_LINGERING_POTION = bind("shelf/lingering_potion");
    public static final TagKey<Item> SHELF_XP_BOTTLE = bind("shelf/xp_bottle");

    public static final TagKey<Item> SHELF_ENDER_PEARL = bind("shelf/ender_pearl");
    public static final TagKey<Item> SHELF_EYE_OF_ENDER = bind("shelf/eye_of_ender");

    public static final TagKey<Item> POTIONS = bind("potions");

    public static final TagKey<Item> LANTERNS = bind("shelf/lanterns");

    private static TagKey<Item> bind(String path) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(Shelved.MOD_ID, path));
    }
}
