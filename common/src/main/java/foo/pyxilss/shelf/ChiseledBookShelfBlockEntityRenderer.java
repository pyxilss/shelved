package foo.pyxilss.shelf;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import foo.pyxilss.Shelved;
import foo.pyxilss.model.StandaloneModelHelper;
import foo.pyxilss.shelf.impl.LayeredShelfItem;
import foo.pyxilss.shelf.impl.OverlayShelfItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.block.ModelBlockRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.ChiseledBookShelfBlockEntity;
import org.joml.Vector3f;
import org.slf4j.Logger;

import java.util.Optional;


public class ChiseledBookShelfBlockEntityRenderer implements BlockEntityRenderer<ChiseledBookShelfBlockEntity> {

    public ChiseledBookShelfBlockEntityRenderer(BlockEntityRendererProvider.Context context) {

    }

    private static final Logger LOGGER = Shelved.LOGGER;

    @Override
    public void render(ChiseledBookShelfBlockEntity blockEntity, float tickDelta, PoseStack poseStack, MultiBufferSource multiBufferSource, int light, int overlay) {
        BlockRenderDispatcher blockRenderDispatcher = Minecraft.getInstance().getBlockRenderer();
        ModelBlockRenderer modelRenderer = blockRenderDispatcher.getModelRenderer();

        Direction dir = blockEntity.getBlockState().getValue(HorizontalDirectionalBlock.FACING);

        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(getRotation(dir.getName())));
        fixPosition(poseStack, dir.getName());

        for (int i = 0; i < 6; i++) { //for each slot
            ItemStack item = blockEntity.getItem(i);
            Optional<? extends ShelfItem> optionalShelfItem = Shelved.getShelfItem(item);

            ShelfItem shelfItem;
            if (optionalShelfItem.isPresent()) { //cant do .orElse cuz of parameterized issues
                shelfItem = optionalShelfItem.get();
            } else {
                shelfItem = Shelved.unknownShelfItem;
            }

            if (optionalShelfItem.isEmpty()) {
                LOGGER.warn("Item type: \"{}\" has tag 'shelved:shelvable' doesn't have any valid shelf tags.", BuiltInRegistries.ITEM.getKey(item.getItem()));
                continue;
            }

            BakedModel model = shelfItem.getModel(i);

            //rendering the base model
            modelRenderer.renderModel(
                    poseStack.last(),
                    multiBufferSource.getBuffer(RenderType.solid()),
                    null,
                    model,
                    1.0f, 1.0f,1.0f,
                    getLight(blockEntity.getLevel(), blockEntity.getBlockPos().offset(dir.getNormal())),
                    overlay
            );

            if (shelfItem instanceof OverlayShelfItem overlayShelfItem) {
                Vector3f tint = TintProvider.getTint(item);
                BakedModel overlayModel = overlayShelfItem.getOverlayModel(i);

                //moving the overlay slightly forward so glint wont cover the whole model
                poseStack.pushPose();
                poseStack.translate(0, 0, -0.0005f);

                modelRenderer.renderModel(
                        poseStack.last(),
                        multiBufferSource.getBuffer(RenderType.cutout()),
                        null,
                        overlayModel,
                        tint.x, tint.y,tint.z,
                        getLight(blockEntity.getLevel(), blockEntity.getBlockPos().offset(dir.getNormal())),
                        overlay
                );

                if (overlayShelfItem.enchantGlint) {
                    modelRenderer.renderModel(
                            poseStack.last(),
                            multiBufferSource.getBuffer(RenderType.glint()),
                            null,
                            overlayModel,
                            1f, 1f, 1f,
                            getLight(blockEntity.getLevel(), blockEntity.getBlockPos().offset(dir.getNormal())),
                            overlay
                    );
                }

                poseStack.popPose();
            }

            if (shelfItem instanceof LayeredShelfItem layeredShelfItem) {
                poseStack.pushPose();
                poseStack.translate(0, 0, -0.0005f);

                int layerId = 0;
                for (BakedModel layerModel : layeredShelfItem.getLayerModels(i)) {
                    Vector3f tint = TintProvider.getLayeredTint(item, layerId);
                    //Vector3f tint = new Vector3f(1f);

                    modelRenderer.renderModel(
                            poseStack.last(),
                            multiBufferSource.getBuffer(RenderType.cutout()),
                            null,
                            layerModel,
                            tint.x, tint.y,tint.z,
                            getLight(blockEntity.getLevel(), blockEntity.getBlockPos().offset(dir.getNormal())),
                            overlay
                    );

                    layerId += 1;
                }

                poseStack.popPose();
            }
        }

        poseStack.popPose();
    }

    private int getLight(Level level, BlockPos pos) {
        int bLight = level.getBrightness(LightLayer.BLOCK, pos);
        int sLight = level.getBrightness(LightLayer.SKY, pos);
        return LightTexture.pack(bLight, sLight);
    }

    private float getRotation(String direction) {
        switch (direction) {
            case "east": return 270f;
            case "south": return 180f;
            case "west": return 90f;
            default: return 0f;
        }
    }

    private void fixPosition(PoseStack stack, String direction) {
        switch (direction) {
            case "east": stack.translate(1,0,0);
            case "south": stack.translate(0,0,-1);
            case "west": stack.translate(-1,0,0);
        }
    }
}
