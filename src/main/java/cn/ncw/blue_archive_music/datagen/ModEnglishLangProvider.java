package cn.ncw.blue_archive_music.datagen;


import cn.ncw.blue_archive_music.base.CommonVariable;
import cn.ncw.blue_archive_music.item.BAModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class ModEnglishLangProvider extends FabricLanguageProvider {

    public ModEnglishLangProvider(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        // Specifying en_us is optional, as it's the default language code
        super(dataOutput, "en_us", registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.@NonNull Provider holderLookup, @NonNull TranslationBuilder translationBuilder) {
        for (String id : CommonVariable.BlueArchiveMusicIds) {
            translationBuilder.add(BAModItems.MUSIC_DISC_ITEMS.get(id), "Music Disc");
            translationBuilder.add(BAModItems.MUSIC_DISC_ITEMS.get(id).getDescriptionId() + ".desc", CommonVariable.get_desc(id));
            translationBuilder.add("blue_archive_music.music." + id, CommonVariable.get_desc(id));
            translationBuilder.add("sound.music_disc.blue_archive_music." + id, "Music Disc: Play");
        }
    }

}
