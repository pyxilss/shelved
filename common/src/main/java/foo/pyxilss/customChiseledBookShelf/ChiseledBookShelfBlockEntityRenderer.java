package foo.pyxilss.customChiseledBookShelf;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import foo.pyxilss.ShelfItem;
import foo.pyxilss.Shelved;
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
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.ChiseledBookShelfBlockEntity;
import org.joml.Vector3f;
import org.slf4j.Logger;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Optional;


public class ChiseledBookShelfBlockEntityRenderer implements BlockEntityRenderer<ChiseledBookShelfBlockEntity> {

    public ChiseledBookShelfBlockEntityRenderer(BlockEntityRendererProvider.Context context) {

    }

    private static final String[] slotNames = {"top_left", "top_mid", "top_right", "bottom_left", "bottom_mid", "bottom_right"};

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
            Optional<ShelfItem> optionalShelfItem = Shelved.getShelfTexture(item);
            if (optionalShelfItem.isEmpty()) {
                continue;
            }

            ShelfItem shelfItem = optionalShelfItem.get();
            ResourceLocation modelLocation = getModelLocation(shelfItem.getTextureName(), i);
            BakedModel model = StandaloneModels.get().getBakedModel(modelLocation);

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

            if (shelfItem.hasOverlay()) {
                Vector3f tint = TintProvider.getTint(item);
                ResourceLocation overlayLocation = getOverlayModelLocation(shelfItem.getOverlayName(), i);
                BakedModel overlayModel = StandaloneModels.get().getBakedModel(overlayLocation);

                //moving the overlay slightly forward so glint wont cover the whole model
                //also since this i made the render type for the base model always solid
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

                if (shelfItem.hasGlint()) {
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
                //moving it back so it doesnt affect other models
                poseStack.translate(0, 0, 0.0005f);
            }
        }

        poseStack.popPose();
    }

    private static ResourceLocation getModelLocation(String item, int slotNum) {
        return ResourceLocation.fromNamespaceAndPath(Shelved.MOD_ID, "shelf/" + item + "/slot_" + slotNames[slotNum]);
    }

    private static ResourceLocation getOverlayModelLocation(String item, int slotNum) {
        return ResourceLocation.fromNamespaceAndPath(Shelved.MOD_ID, "overlay/" + item + "/slot_" + slotNames[slotNum]);
    }

    public static Collection<ResourceLocation> getModelKeys() {
        ArrayList<ResourceLocation> keys = new ArrayList<>();
        for (ShelfItem item : Shelved.getShelfItems()) {
            for (int i = 0; i < 6; i++) {
                keys.add(getModelLocation(item.getTextureName(), i));

                if (item.hasOverlay()) {
                    ResourceLocation loc = getOverlayModelLocation(item.getOverlayName(), i);
                    if (!keys.contains(loc)) {
                        keys.add(loc);
                    }
                }
            }
        }
        return keys;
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
