package foo.pyxilss.customChiseledBookShelf;

import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;

/** intermediate class used to bridge client and common code */
public interface StandaloneModelAccess {
    BakedModel getBakedModel(ResourceLocation location);
}
