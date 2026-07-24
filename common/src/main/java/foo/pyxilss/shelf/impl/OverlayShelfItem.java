package foo.pyxilss.shelf.impl;

import foo.pyxilss.model.StandaloneModelHelper;
import foo.pyxilss.shelf.ShelfItem;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class OverlayShelfItem extends TagShelfItem {
    private final ResourceLocation overlayModelLocation;
    public final boolean enchantGlint;

    public OverlayShelfItem(ResourceLocation modelFolderLocation, TagKey<Item> tag, ResourceLocation overlayModelLocation) {
        super(modelFolderLocation, tag);
        this.overlayModelLocation = overlayModelLocation;
        this.enchantGlint = false;
    }

    public OverlayShelfItem(ResourceLocation modelFolderLocation, TagKey<Item> tag, ResourceLocation overlayModelLocation, boolean enchantGlint) {
        super(modelFolderLocation, tag);
        this.overlayModelLocation = overlayModelLocation;
        this.enchantGlint = enchantGlint;
    }

    public BakedModel getOverlayModel(int slot) {
        ResourceLocation location = this.getOverlayLocation(slot);
        return StandaloneModelHelper.get(location);
    }

    public ResourceLocation getOverlayLocation(int slot) {
        assert slot > 0 && slot < 6;
        return this.overlayModelLocation.withSuffix(ShelfItem.slotNames[slot]);
    }
}
