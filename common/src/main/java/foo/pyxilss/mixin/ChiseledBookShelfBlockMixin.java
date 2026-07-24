package foo.pyxilss.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import foo.pyxilss.Shelved;
import foo.pyxilss.util.ShelvedItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ChiseledBookShelfBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChiseledBookShelfBlock.class)
public abstract class ChiseledBookShelfBlockMixin extends BaseEntityBlock {
    protected ChiseledBookShelfBlockMixin(Properties properties) {
        super(properties);
    }

    //NOTE: if minecraft:bookshelf_books isnt used elsewhere, could probably just add
    //      shelved:shelvable to a tag json for minecraft:bookshelf_books to achieve the same function
    /** Replaces the tag that is checked from minecraft:bookshelf_books to shelved:shelvable
     */
    @ModifyArg(method = "useItemOn", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;is(Lnet/minecraft/tags/TagKey;)Z"), index = 0)
    private TagKey<Item> useItemOnTagCheck(TagKey<Item> arg) {
        return ShelvedItemTags.SHELVABLE;
    }

    @Inject(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/ChiseledBookShelfBlock;registerDefaultState(Lnet/minecraft/world/level/block/state/BlockState;)V"))
    private void addLightProperty(Properties properties, CallbackInfo ci, @Local(name = "blockState") BlockState blockState) {
        blockState = blockState.setValue(Shelved.LIGHT_LEVEL, 0);
    }

    @ModifyArg(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/BaseEntityBlock;<init>(Lnet/minecraft/world/level/block/state/BlockBehaviour$Properties;)V"))
    private static Properties emitLight(Properties arg) {
        arg = arg.lightLevel((BlockState state) -> {
            return state.getValue(Shelved.LIGHT_LEVEL);
        });
        return arg;
    }

    /** Adds the LIGHT_LEVEL integer property to the blockstate definition
     */
    @Inject(method = "createBlockStateDefinition", at = @At(value = "TAIL"))
    private void addLightPropertyDefinition(StateDefinition.Builder<Block, BlockState> builder, CallbackInfo ci) {
        builder.add(Shelved.LIGHT_LEVEL);
    }
}
