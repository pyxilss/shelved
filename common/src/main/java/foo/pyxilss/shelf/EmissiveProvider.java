package foo.pyxilss.shelf;

import foo.pyxilss.Shelved;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Optional;
import java.util.function.Consumer;

public class EmissiveProvider {
    private static final Collection<Emitter> emitters = new ArrayList<>();

    public static void registerEmitter(Emitter emitter) {
        emitters.add(emitter);
    }

    public static int getLightLevel(ItemStack item) {
        for (Emitter e : emitters) {
            Optional<Integer> light = e.getLight(item);
            if (light.isPresent()) {
                return light.get();
            }
        }



        return 0;
    }

    public interface Emitter {
        Optional<Integer> getLight(ItemStack item);
    }
}
