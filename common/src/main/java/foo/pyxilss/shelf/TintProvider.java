package foo.pyxilss.shelf;

import net.minecraft.world.item.ItemStack;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.Collection;
import java.util.function.Predicate;

public class TintProvider {
    private static final Collection<Tint> tints = new ArrayList<>();
    private static final Collection<LayeredTint> layeredTints = new ArrayList<>();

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

    public static Vector3f getLayeredTint(ItemStack item, int tintIndex) {
        for (LayeredTint tint : layeredTints) {
            if (tint.condition.test(item)) {
                return tint.giver.get(item, tintIndex);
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

    public static void registerLayeredTint(Predicate<ItemStack> condition, LayeredTintGiver giver) {
        layeredTints.add(new LayeredTint(condition, giver));
    }

    public interface TintGiver {
        Vector3f get(ItemStack item);
    }

    public interface LayeredTintGiver {
        Vector3f get(ItemStack item, int layerIndex);
    }

    private record Tint(Predicate<ItemStack> condition, TintGiver giver) {}
    private record LayeredTint(Predicate<ItemStack> condition, LayeredTintGiver giver) {}

}