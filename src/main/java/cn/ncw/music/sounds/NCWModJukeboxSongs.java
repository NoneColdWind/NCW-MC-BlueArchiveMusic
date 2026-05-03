package cn.ncw.music.sounds;

import cn.ncw.music.NCWMusic;
import cn.ncw.music.base.CommonVariable;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.JukeboxSong;

import java.util.HashMap;
import java.util.Map;

public class NCWModJukeboxSongs {

    public static final Map<String, ResourceKey<JukeboxSong>> JUKEBOX_SONGS = new HashMap<>();

    static {
        for (String id :  CommonVariable.BlueArchiveMusicIds) {
            JUKEBOX_SONGS.put(id, registerJukeboxSong(id));
        }
    }

    public static ResourceKey<JukeboxSong> registerJukeboxSong(String id) {
        return ResourceKey.create(Registries.JUKEBOX_SONG, Identifier.fromNamespaceAndPath(NCWMusic.MOD_ID, id));
    }

    public static void initialize() {

    }

}
