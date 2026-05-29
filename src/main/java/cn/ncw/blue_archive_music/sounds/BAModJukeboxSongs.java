package cn.ncw.blue_archive_music.sounds;

import cn.ncw.blue_archive_music.BAMusic;
import cn.ncw.blue_archive_music.base.CommonVariable;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.JukeboxSong;

import java.util.HashMap;
import java.util.Map;

public class BAModJukeboxSongs {

    public static final Map<String, ResourceKey<JukeboxSong>> JUKEBOX_SONGS = new HashMap<>();

    static {
        for (String id :  CommonVariable.BlueArchiveMusicIds) {
            JUKEBOX_SONGS.put(id, registerJukeboxSong(id));
        }
    }

    public static ResourceKey<JukeboxSong> registerJukeboxSong(String id) {
        return ResourceKey.create(Registries.JUKEBOX_SONG, Identifier.fromNamespaceAndPath(BAMusic.MOD_ID, id));
    }

    public static void initialize() {

    }

}
