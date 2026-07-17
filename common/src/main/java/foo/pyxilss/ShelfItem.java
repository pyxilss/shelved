package foo.pyxilss;

import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public class ShelfItem {
    private final String textureName;
    private final Optional<TagKey<Item>> tag;
    private final String overlayTexture;
    private final boolean hasGlint;

    public ShelfItem(String texture) {
        this(texture, null);
    }

    public ShelfItem(String texture, TagKey<Item> tag1) {
        this(texture, tag1, "");
    }

    public ShelfItem(String texture, TagKey<Item> tag, String overlay) {
        this(texture, tag, overlay, false);
    }

    public ShelfItem(String texture, TagKey<Item> tag, String overlay, boolean glint) {
        this.textureName = texture;
        this.tag = Optional.ofNullable(tag);
        this.overlayTexture = overlay;
        this.hasGlint = glint;
    }

    public String getTextureName() {
        return textureName;
    }

    public boolean hasTag() {
        return tag.isPresent();
    }

    @Nullable
    public TagKey<Item> getTag() {
        return tag.orElse(null);
    }

    public boolean hasOverlay() {
        return !overlayTexture.equals("");
    }

    public boolean hasGlint() {
        return hasGlint;
    }

    public String getOverlayName() {
        return overlayTexture;
    }
}
