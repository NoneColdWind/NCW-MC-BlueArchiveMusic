package cn.ncw.blue_archive_music.datagen;

import cn.ncw.blue_archive_music.base.CommonVariable;
import cn.ncw.blue_archive_music.item.BAModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class ModChineseLangProvider extends FabricLanguageProvider {

    public ModChineseLangProvider(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        // Specifying zh_cn is optional, as it's the default language code
        super(dataOutput, "zh_cn", registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.@NonNull Provider holderLookup, @NonNull TranslationBuilder translationBuilder) {
        for (String id : CommonVariable.BlueArchiveMusicIds) {
            translationBuilder.add(BAModItems.MUSIC_DISC_ITEMS.get(id), "音乐唱片");
            translationBuilder.add(BAModItems.MUSIC_DISC_ITEMS.get(id).getDescriptionId() + ".desc", CommonVariable.get_desc(id));
            translationBuilder.add("blue_archive_music.music." + id, CommonVariable.get_desc(id));
            translationBuilder.add("sound.music_disc.blue_archive_music." + id, "音乐唱片: 播放");
        }

    }

}
