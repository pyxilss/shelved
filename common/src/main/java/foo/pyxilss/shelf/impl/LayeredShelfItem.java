package foo.pyxilss.shelf.impl;

import foo.pyxilss.shelf.ShelfItem;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

public class LayeredShelfItem extends TagShelfItem {
    private final Collection<ShelfItemLayer> layers = new ArrayList<>();

    public LayeredShelfItem(ResourceLocation modelFolderLocation, TagKey<Item> tag, ShelfItemLayer... layers) {
        super(modelFolderLocation, tag);

        this.layers.addAll(Arrays.asList(layers));
    }

    public Collection<ResourceLocation> getLayerLocations() {
        ArrayList<ResourceLocation> locations = new ArrayList<>();
        for (ShelfItemLayer layer : layers) {
            for (int i = 0; i < 6; i++) {
                locations.add(layer.getModelLocation(i));
            }
        }
        return locations;
    }

    public Collection<BakedModel> getLayerModels(int slot) {
        ArrayList<BakedModel> models = new ArrayList<>();
        for (ShelfItemLayer layer : layers) {
            models.add(layer.getModel(slot));
        }
        return models;
    }
}
