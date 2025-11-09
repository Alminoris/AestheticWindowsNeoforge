package net.alminoris.aestheticwindows.sound;

import net.alminoris.aestheticwindows.AestheticWindows;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;


public class ModSounds
{
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, AestheticWindows.MOD_ID);

    public static final DeferredHolder<SoundEvent, SoundEvent> OPEN_WINDOW = registerSound("open_window");
    public static final DeferredHolder<SoundEvent, SoundEvent> CLOSE_WINDOW = registerSound("close_window");


    private static DeferredHolder<SoundEvent, SoundEvent> registerSound(String name) {
        return SOUND_EVENTS.register(name,
                () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(AestheticWindows.MOD_ID, name)));
    }

    public static void register(IEventBus eventBus)
    {
        SOUND_EVENTS.register(eventBus);
    }
}