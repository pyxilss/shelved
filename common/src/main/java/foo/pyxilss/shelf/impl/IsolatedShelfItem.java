package foo.pyxilss.shelf.impl;

import foo.pyxilss.shelf.ShelfItem;
import net.minecraft.resources.ResourceLocation;

/** Literally just a dummy implementation for untagged ShelfItems, shouldnt be used.
 */
public class IsolatedShelfItem extends ShelfItem {
    public IsolatedShelfItem(ResourceLocation modelFolderLocation) {
        super(modelFolderLocation);
    }
}
