package cn.ncw.blue_archive_music.datagen;

import cn.ncw.blue_archive_music.base.CommonVariable;
import cn.ncw.blue_archive_music.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, String modid, ExistingFileHelper existingFileHelper) {
        super(output, modid, existingFileHelper);
    }

    @Override
    protected void registerModels() {

        for (String id : CommonVariable.BlueArchiveMusicIds) {
            basicItem(ModItems.BlueArchiveMusicDiscItems.get(id).get());
        }

    }

}
