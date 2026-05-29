package cn.ncw.blue_archive_music.datagen;

import cn.ncw.blue_archive_music.base.CommonVariable;
import cn.ncw.blue_archive_music.item.BAModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import org.jspecify.annotations.NonNull;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(@NonNull BlockModelGenerators blockStateModelGenerator) {
    }

    @Override
    public void generateItemModels(@NonNull ItemModelGenerators itemModelGenerator) {

        for (String id : CommonVariable.BlueArchiveMusicIds) {
            itemModelGenerator.generateFlatItem(BAModItems.MUSIC_DISC_ITEMS.get(id), ModelTemplates.MUSIC_DISC);
        }

    }

    @Override
    public @NonNull String getName() {
        return "ModModelProvider";
    }

}
