package cn.ncw.music.datagen;


import cn.ncw.music.base.CommonVariable;
import cn.ncw.music.item.NCWModItems;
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
            translationBuilder.add(NCWModItems.MUSIC_DISC_ITEMS.get(id), "Music Disc");
            translationBuilder.add(NCWModItems.MUSIC_DISC_ITEMS.get(id) + ".desc", CommonVariable.get_desc(id));
        }
    }

}
