package cn.ncw.blue_archive_music.sound;

import cn.ncw.blue_archive_music.BAMusic;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.Dictionary;
import java.util.Hashtable;

import static cn.ncw.blue_archive_music.base.CommonVariable.BlueArchiveMusicIds;


public class ModSoundEvents {

    public static Dictionary<String, RegistryObject<SoundEvent>> BlueArchiveMusicSoundEvents = new Hashtable<>();

    public static final DeferredRegister<SoundEvent> soundEventDeferredRegister = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, BAMusic.MOD_ID);

    private static RegistryObject<SoundEvent> register(String name) {
        return soundEventDeferredRegister.register(name, () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(BAMusic.MOD_ID, name)));
    }

    static {
        for (String id : BlueArchiveMusicIds) {
            BlueArchiveMusicSoundEvents.put(id, register("music." + id));
        }
    }

    public static void registerSoundEvents() {

    }

}
