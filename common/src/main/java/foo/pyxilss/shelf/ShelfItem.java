package foo.pyxilss.shelf;

import foo.pyxilss.model.StandaloneModelHelper;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;

public abstract class ShelfItem {
    protected static final String[] slotNames = {"slot_top_left", "slot_top_mid", "slot_top_right", "slot_bottom_left", "slot_bottom_mid", "slot_bottom_right"};

    private final ResourceLocation modelFolderLocation;

    public ShelfItem(ResourceLocation modelFolderLocation) {
        this.modelFolderLocation = modelFolderLocation;
    }

    public BakedModel getModel(int slot) {
        ResourceLocation location = this.getModelLocation(slot);
        return StandaloneModelHelper.get(location);
    }

    public ResourceLocation getModelLocation(int slot) {
        assert slot > 0 && slot < 6;
        return this.modelFolderLocation.withSuffix(slotNames[slot]);
    }
}
