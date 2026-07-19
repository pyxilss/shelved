package foo.pyxilss.customChiseledBookShelf;

import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;

public class StandaloneModelHelper {
    private static StandaloneModelAccess access;

    public static void init(StandaloneModelAccess modelAccess) {
        access = modelAccess;
    }

    /**
     * Provides the BakedModel located at the give ResourceLocation
     * @param location The ResourceLocation of the model.
     * @return The BakedModel at the given ResourceLocation
     */
    public static BakedModel get(ResourceLocation location) {
        return access.getBakedModel(location);
    }
}
