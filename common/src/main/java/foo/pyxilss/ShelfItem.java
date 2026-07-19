package foo.pyxilss;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public class ShelfItem {
    private final ResourceLocation modelLocation;
    private final Optional<TagKey<Item>> tag;
    private final Optional<ResourceLocation> overlayLocation;
    private final boolean hasGlint;

    private static final String[] slotNames = {"slot_top_left", "slot_top_mid", "slot_top_right", "slot_bottom_left", "slot_bottom_mid", "slot_bottom_right"};

    /**
     * Only internal use for fallback model references: empty & unknown
     * @param modelLocation The ResourceLocation referencing a folder that holds all the slot models
     *                      for the ShelfItem
     */
    protected ShelfItem(ResourceLocation modelLocation) {
        this(modelLocation, null);
    }

    /**
     * Creates a ShelfItem that displays a texture when a placed item has the provided tag
     * @param modelLocation The ResourceLocation referencing a folder that holds all the slot models
     *                      for the ShelfItem
     * @param tag The tag that will cause this ShelfItem to be displayed if a given item has it.
     *            (If an item has multiple valid tags, the one that is registered first will be displayed)
     */
    public ShelfItem(ResourceLocation modelLocation, TagKey<Item> tag) {
        this.modelLocation = modelLocation;
        this.tag = Optional.ofNullable(tag);
        this.overlayLocation = Optional.empty();
        this.hasGlint = false;
    }

    /**
     * Creates a ShelfItem that displays a texture when a placed item has the provided tag
     * @param modelLocation The ResourceLocation referencing a folder that holds all the slot models
     *                      for the ShelfItem
     * @param tag The tag that will cause this ShelfItem to be displayed if a given item has it.
     *            (If an item has multiple valid tags, the one that is registered first will be displayed)
     * @param overlayLocation A ResourceLocation referencing a folder like the modelLocation, but will
     *                        be displayed above the base texture and can be tinted. See TintProvider.
     */
    public ShelfItem(ResourceLocation modelLocation, TagKey<Item> tag, ResourceLocation overlayLocation) {
        this(modelLocation, tag, overlayLocation, false);
    }

    /**
     * Creates a ShelfItem that displays a texture when a placed item has the provided tag
     * @param modelLocation The ResourceLocation referencing a folder that holds all the slot models
     *                      for the ShelfItem
     * @param tag The tag that will cause this ShelfItem to be displayed if a given item has it.
     *            (If an item has multiple valid tags, the one that is registered first will be displayed)
     * @param overlayLocation A ResourceLocation referencing a folder like the modelLocation, but will
     *                        be displayed above the base texture and can be tinted. See TintProvider.
     * @param glint If true, the overlay will have the enchantment glint.
     */
    public ShelfItem(ResourceLocation modelLocation, TagKey<Item> tag, ResourceLocation overlayLocation, boolean glint) {
        this.modelLocation = modelLocation;
        this.tag = Optional.of(tag);
        this.overlayLocation = Optional.of(overlayLocation);
        this.hasGlint = glint;
    }

    /**
     * Returns the ResourceLocation of the base model associated with this ShelfItem and provided slot number.
     * @param slot The slot 0-5 of the chiseledBookshelf that will be returned.
     * @return The resource location of the base model associated with the ShelfItem and slot to be passed to
     *         StandaloneModelHelper to get a BakedModel for rendering.
     */
    public ResourceLocation getModelLocation(int slot) {
        assert slot > 0 && slot < 6;
        return modelLocation.withSuffix(slotNames[slot]);
    }

    public boolean hasTag() {
        return tag.isPresent();
    }

    @Nullable
    public TagKey<Item> getTag() {
        return tag.orElse(null);
    }

    public boolean hasOverlay() {
        return overlayLocation.isPresent();
    }

    public boolean hasGlint() {
        return hasGlint;
    }

    /**
     * Returns the ResourceLocation of the overlay model associated with this ShelfItem and provided slot number.
     * @param slot The slot 0-5 of the chiseledBookshelf that will be returned.
     * @return The resource location of the overlay model associated with the ShelfItem and slot to be passed to
     *         StandaloneModelHelper to get a BakedModel for rendering.
     */
    public ResourceLocation getOverlayLocation(int slot) {
        assert slot > 0 && slot < 6;
        return overlayLocation.get().withSuffix(slotNames[slot]);
    }
}
