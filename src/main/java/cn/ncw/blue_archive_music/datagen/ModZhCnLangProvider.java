package cn.ncw.blue_archive_music.datagen;

import cn.ncw.blue_archive_music.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

import static cn.ncw.blue_archive_music.base.CommonVariable.*;

public class ModZhCnLangProvider extends LanguageProvider {
    public ModZhCnLangProvider(PackOutput output, String modid) {
        super(output, modid, "zh_cn");
    }

    @Override
    protected void addTranslations() {

        for (String id : BlueArchiveMusicIds) {
            add(ModItems.BlueArchiveMusicDiscItems.get(id).get(), "音乐唱片");
            add(ModItems.BlueArchiveMusicDiscItems.get(id).get().getDescriptionId() + ".desc", get_desc(id));
            add("sound.music.blue_archive_music." + id, "音乐: 播放");
        }

    }
}
