package foo.pyxilss.customChiseledBookShelf;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.FastColor.ARGB32;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.PotionContents;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.Collection;
import java.util.function.Predicate;

public class TintProvider {
    private static final Collection<Tint> tints = new ArrayList<>();

    /**
     * Gets the tint of the overlay of a ShelfItem based on its ItemStack
     * @param item The item placed in the bookshelf
     * @return The overlay tint of that bookshelf slot
     */
    public static Vector3f getTint(ItemStack item) {

        for (Tint tint : tints) {
            if (tint.condition.test(item)) {
                return tint.giver.get(item);
            }
        }

        return new Vector3f(1f);
    }

    /**
     * Registers a tint to be applied to a ShelfItem's overlay when the condition is met. <br>
     * Only needs to be called if you want the overlay's color to be different from the original texture.
     * @param condition The condition specifying whether this tint should be applied
     * @param giver Gives a Vector3f with each value 0-1 that defines a color with XYZ corresponding to RGB
     */
    public static void registerTint(Predicate<ItemStack> condition, TintGiver giver) {
        tints.add(new Tint(condition, giver));
    }

    public interface TintGiver {
        Vector3f get(ItemStack item);
    }

    private record Tint(Predicate<ItemStack> condition, TintGiver giver) {}
}