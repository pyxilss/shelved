package foo.pyxilss.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import foo.pyxilss.Shelved;
import foo.pyxilss.shelf.EmissiveProvider;
import foo.pyxilss.util.ShelvedItemTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.tags.TagKey;
import net.minecraft.world.Container;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ChiseledBookShelfBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ChiseledBookShelfBlockEntity.class)
public abstract class ChiseledBookShelfBlockEntityMixin extends BlockEntity implements Container {
    @Shadow
    @Final
    private NonNullList<ItemStack> items;

    @Shadow
    @Final
    private static Logger LOGGER;

    public ChiseledBookShelfBlockEntityMixin(BlockEntityType<?> blockEntityType, BlockPos blockPos, BlockState blockState) {
        super(blockEntityType, blockPos, blockState);
    }

    //replacing the check for ItemTags.BookShelfBooks or wtv with a custom tag for readability even tho i think its unused otherwise
    @ModifyArg(method = "setItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;is(Lnet/minecraft/tags/TagKey;)Z"), index = 0)
    private TagKey<Item> setItemTagCheck(TagKey<Item> arg) {
        return ShelvedItemTags.SHELVABLE;
    }

    @ModifyArg(method = "canPlaceItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;is(Lnet/minecraft/tags/TagKey;)Z"), index = 0)
    private TagKey<Item> canPlaceItemTagCheck(TagKey<Item> arg) {
        return ShelvedItemTags.SHELVABLE;
    }

    @Redirect(method = "updateState", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/entity/ChiseledBookShelfBlockEntity;getBlockState()Lnet/minecraft/world/level/block/state/BlockState;"))
    private BlockState updateLightLevel(ChiseledBookShelfBlockEntity instance) {
        BlockState blockState = instance.getBlockState();
        int light = 0;
        for (ItemStack item : items) {
            light += EmissiveProvider.getLightLevel(item);
        }
        blockState = blockState.setValue(Shelved.LIGHT_LEVEL, Math.min(light, 15));
        return blockState;
    }

    /** since the inventory is needing to be synced, im overriding the packet behavior (which can apparently be done with mixins)
     * bless kaupenjoe for coming in clutch with showing how to do this
     */
    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @NotNull
    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveWithoutMetadata(registries);
    }
}
