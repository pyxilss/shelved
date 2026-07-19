package foo.pyxilss.fabric.client;

import foo.pyxilss.customChiseledBookShelf.ChiseledBookShelfBlockEntityRenderer;
import foo.pyxilss.customChiseledBookShelf.StandaloneModelHelper;
import foo.pyxilss.util.ResourceKeyProvider;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntityType;

public final class ShelvedFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        //registering the custom chiseled bookshelf renderer
        BlockEntityRenderers.register(BlockEntityType.CHISELED_BOOKSHELF, ChiseledBookShelfBlockEntityRenderer::new);

        ModelLoadingPlugin.register(context -> {
            context.addModels(ResourceKeyProvider.getModelLocations());
        });

        StandaloneModelHelper.init((ResourceLocation location) -> {
            return Minecraft.getInstance().getModelManager().getModel(location);
        });
    }
}
