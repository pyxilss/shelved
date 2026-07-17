package foo.pyxilss;


import com.google.common.collect.ImmutableSet;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;

public final class Shelved {
    public static final String MOD_ID = "shelved";

    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    //private static final List<String> registeredShelfItems = new ArrayList<>();
    //private static final Map<TagKey<Item>, String> shelfItemTags = new HashMap<>();

    private static final HashMap<String, ShelfItem> shelfItems = new HashMap<>();

    public static void init() {
        //default
        registerShelfItem(new ShelfItem("unknown"));
        registerShelfItem(new ShelfItem("empty"));
        //books
        registerShelfItem(new ShelfItem("book", ShelvedItemTags.SHELF_BOOK));
        registerShelfItem(new ShelfItem("book_and_quill", ShelvedItemTags.SHELF_BOOK_AND_QUILL));
        registerShelfItem("enchanted_book", new ShelfItem("empty", ShelvedItemTags.SHELF_ENCHANTED_BOOK, "enchanted_book", true));
        //mob heads
        registerShelfItem(new ShelfItem("creeper_head", ShelvedItemTags.SHELF_CREEPER_HEAD));
        registerShelfItem(new ShelfItem("skeleton_skull", ShelvedItemTags.SHELF_SKELETON_SKULL));
        registerShelfItem(new ShelfItem("wither_skull", ShelvedItemTags.SHELF_WITHER_SKULL));
        registerShelfItem(new ShelfItem("zombie_head", ShelvedItemTags.SHELF_ZOMBIE_HEAD));
        //bottle & potion
        registerShelfItem(new ShelfItem("bottle", ShelvedItemTags.SHELF_BOTTLE));
        registerShelfItem(new ShelfItem("potion", ShelvedItemTags.SHELF_POTION, "potion"));
        registerShelfItem(new ShelfItem("splash_potion", ShelvedItemTags.SHELF_SPLASH_POTION, "potion"));
        registerShelfItem(new ShelfItem("lingering_potion", ShelvedItemTags.SHELF_LINGERING_POTION, "potion"));
        registerShelfItem("xp_bottle", new ShelfItem("empty", ShelvedItemTags.SHELF_XP_BOTTLE, "xp_bottle", true));
        //pearls
        registerShelfItem(new ShelfItem("ender_pearl", ShelvedItemTags.SHELF_ENDER_PEARL));
        registerShelfItem(new ShelfItem("eye_of_ender", ShelvedItemTags.SHELF_EYE_OF_ENDER));
        //candle
        registerShelfItem(new ShelfItem("candle", ItemTags.CANDLES, "candle"));
    }

    public static void registerShelfItem(String customName, ShelfItem item) {
        shelfItems.put(customName, item);
    }

    public static void registerShelfItem(ShelfItem item) {
        shelfItems.put(item.getTextureName(), item);
    }


    public static Optional<ShelfItem> getShelfItemFromTag(TagKey<Item> tag) {
        for (ShelfItem item : shelfItems.values()) {
            if (item.hasTag()) {
                if (item.getTag().equals(tag)) {
                    return Optional.of(item);
                }
            }
        }
        return Optional.empty();
    }

    public static Optional<ShelfItem> getShelfTexture(ItemStack item) {
        if (item.isEmpty()) {
            return Optional.of(shelfItems.get("empty"));
        }

        Iterator<TagKey<Item>> iterator = item.getTags().iterator();

        while (iterator.hasNext()) {
            TagKey<Item> tag = iterator.next();
            Optional<ShelfItem> shelfItem = getShelfItemFromTag(tag);

            if (shelfItem.isPresent()) {
                return shelfItem;
            }
        }

        return Optional.empty();
    }

    public static Collection<ShelfItem> getShelfItems() {
        return shelfItems.values();
    }

}
