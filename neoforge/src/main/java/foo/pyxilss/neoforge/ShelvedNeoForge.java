package foo.pyxilss.neoforge;

import foo.pyxilss.customChiseledBookShelf.ChiseledBookShelfBlockEntityRenderer;
import foo.pyxilss.customChiseledBookShelf.StandaloneModels;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;

import foo.pyxilss.Shelved;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.common.NeoForge;

@Mod(Shelved.MOD_ID)
public final class ShelvedNeoForge {
    public ShelvedNeoForge(IEventBus modBus) {
        // Run our common setup.
        Shelved.init();

        //modBus.register(new ClientEventListener());
    }
}
