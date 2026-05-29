package cn.ncw.blue_archive_music.sounds;

import cn.ncw.blue_archive_music.BAMusic;
import cn.ncw.blue_archive_music.base.CommonVariable;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class BAModSoundEvents {

    public static Map<String, SoundEvent> SOUND_EVENTS = new HashMap<>();

    static {
        for (String id :  CommonVariable.BlueArchiveMusicIds) {
            SoundEvent soundEvent = registerSound("music_disc." + id);
            SOUND_EVENTS.put(id, soundEvent);
        }
    }

    private static SoundEvent registerSound(String id) {
        Identifier identifier = Identifier.fromNamespaceAndPath(BAMusic.MOD_ID, id);

        return Registry.register(BuiltInRegistries.SOUND_EVENT, identifier, SoundEvent.createVariableRangeEvent(identifier));
    }

    // This static method starts class initialization, which then initializes
    // the static class variables (e.g. ITEM_METAL_WHISTLE).
    public static void initialize() {
        BAMusic.LOGGER.info("Registering " + BAMusic.MOD_ID + " Sounds");
        // Technically this method can stay empty, but some developers like to notify
        // the console, that certain parts of the mod have been successfully initialized
    }

}
