package foo.pyxilss.shelf.impl;

import foo.pyxilss.shelf.ShelfItem;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;


public class TagShelfItem extends ShelfItem {
    private final TagKey<Item> tag;

    public TagShelfItem(ResourceLocation modelFolderLocation, TagKey<Item> tag) {
        super(modelFolderLocation);

        this.tag = tag;
    }

    public TagKey<Item> getTag() {
        return this.tag;
    }
}
