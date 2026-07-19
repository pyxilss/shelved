package foo.pyxilss.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import foo.pyxilss.util.ShelvedItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.ChiseledBookShelfBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;

@Mixin(ChiseledBookShelfBlock.class)
public abstract class ChiseledBookShelfBlockMixin extends BaseEntityBlock {
    protected ChiseledBookShelfBlockMixin(Properties properties) {
        super(properties);
    }

    /** Replaces the tag that is checked from minecraft:bookshelf_books to shelved:shelvable
     */
    @ModifyArg(method = "useItemOn", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;is(Lnet/minecraft/tags/TagKey;)Z"), index = 0)
    private TagKey<Item> useItemOnTagCheck(TagKey<Item> arg, @Local(argsOnly = true) ItemStack itemStack) {
        return ShelvedItemTags.SHELVABLE;
    }
}
