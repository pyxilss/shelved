package foo.pyxilss.neoforge;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

import foo.pyxilss.Shelved;

@Mod(Shelved.MOD_ID)
public final class ShelvedNeoForge {
    public ShelvedNeoForge(IEventBus modBus) {
        // Run our common setup.
        Shelved.init();

        //modBus.register(new ClientEventListener());
    }
}
