package cn.ncw.blue_archive_music.datagen;

import cn.ncw.blue_archive_music.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

import static cn.ncw.blue_archive_music.base.CommonVariable.*;

public class ModEnUsLangProvider extends LanguageProvider {
    public ModEnUsLangProvider(PackOutput output, String modid) {
        super(output, modid, "en_us");
    }

    @Override
    protected void addTranslations() {

        for (String id : BlueArchiveMusicIds) {
            add(ModItems.BlueArchiveMusicDiscItems.get(id).get(), "Music Disc");
            add(ModItems.BlueArchiveMusicDiscItems.get(id).get().getDescriptionId() + ".desc", get_desc(id));
            add("sound.music.blue_archive_music." + id, "Music: Play");
        }

    }
}
