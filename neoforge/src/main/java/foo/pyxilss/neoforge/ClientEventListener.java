package foo.pyxilss.neoforge;

import foo.pyxilss.Shelved;
import foo.pyxilss.customChiseledBookShelf.ChiseledBookShelfBlockEntityRenderer;
import foo.pyxilss.customChiseledBookShelf.StandaloneModels;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;

@EventBusSubscriber(
        modid = Shelved.MOD_ID,
        value = Dist.CLIENT
)
public class ClientEventListener {
    @SubscribeEvent
    public static void registerAdditional(ModelEvent.RegisterAdditional event) {
        Shelved.LOGGER.info("Registering Models!");

        for (ResourceLocation location : ChiseledBookShelfBlockEntityRenderer.getModelKeys()) {
            event.register(ModelResourceLocation.standalone(location));
        }

        StandaloneModels.init((ResourceLocation location) -> {
            return Minecraft.getInstance().getModelManager().getModel(ModelResourceLocation.standalone(location));
        });
    }

    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        BlockEntityRenderers.register(BlockEntityType.CHISELED_BOOKSHELF, ChiseledBookShelfBlockEntityRenderer::new);
    }
}
