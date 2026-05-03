package cn.ncw.music.sounds;

import cn.ncw.music.NCWMusic;
import cn.ncw.music.base.CommonVariable;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

import java.util.HashMap;
import java.util.Map;

public class NCWModSoundEvents {

    public static Map<String, SoundEvent> SOUND_EVENTS = new HashMap<>();



    static {
        for (String id :  CommonVariable.BlueArchiveMusicIds) {
            SOUND_EVENTS.put(id, registerSound("music_disc." + id));
        }
    }

    private static SoundEvent registerSound(String id) {
        Identifier identifier = Identifier.fromNamespaceAndPath(NCWMusic.MOD_ID, id);

        return Registry.register(BuiltInRegistries.SOUND_EVENT, identifier, SoundEvent.createVariableRangeEvent(identifier));
    }

    // This static method starts class initialization, which then initializes
    // the static class variables (e.g. ITEM_METAL_WHISTLE).
    public static void initialize() {
        NCWMusic.LOGGER.info("Registering " + NCWMusic.MOD_ID + " Sounds");
        // Technically this method can stay empty, but some developers like to notify
        // the console, that certain parts of the mod have been successfully initialized
    }

}
