package foo.pyxilss.util;

import foo.pyxilss.Shelved;
import foo.pyxilss.shelf.ShelfItem;
import foo.pyxilss.shelf.impl.LayeredShelfItem;
import foo.pyxilss.shelf.impl.OverlayShelfItem;
import net.minecraft.resources.ResourceLocation;

import java.util.ArrayList;
import java.util.Collection;

public class ResourceKeyProvider {
    public static ResourceLocation getModelLocation(String folderName) {
        return ResourceLocation.fromNamespaceAndPath(Shelved.MOD_ID, "shelf/" + folderName + "/");
    }

    public static ResourceLocation getOverlayLocation(String folderName) {
        return ResourceLocation.fromNamespaceAndPath(Shelved.MOD_ID, "overlay/" + folderName + "/");
    }

    /**
     *
     * @return Returns all keys of model files in the folders that are registered in the Shelved class
     */
    public static Collection<ResourceLocation> getModelLocations() {
        ArrayList<ResourceLocation> keys = new ArrayList<>();
        for (ShelfItem item : Shelved.getShelfItems()) {
            for (int i = 0; i < 6; i++) {
                ResourceLocation modelLoc = item.getModelLocation(i);
                if (!keys.contains(modelLoc)) {
                    keys.add(modelLoc);
                }

                if (item instanceof OverlayShelfItem overlayItem) {
                    ResourceLocation overlayLoc = overlayItem.getOverlayLocation(i);
                    if (!keys.contains(overlayLoc)) {
                        keys.add(overlayLoc);
                    }
                }
            }

            if (item instanceof LayeredShelfItem layeredItem) {
                keys.addAll(layeredItem.getLayerLocations());
            }
        }

        for (int i = 0; i < 6; i++) {
            keys.add(Shelved.emptyShelfItem.getModelLocation(i));
            keys.add(Shelved.unknownShelfItem.getModelLocation(i));
        }
        return keys;
    }
}
