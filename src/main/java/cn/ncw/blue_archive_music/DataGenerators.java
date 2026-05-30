package cn.ncw.blue_archive_music;

import cn.ncw.blue_archive_music.datagen.*;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = BAMusic.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DataGenerators {

    @SubscribeEvent
    public static void onGatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper helper = event.getExistingFileHelper();

        BlockTagsProvider blockTagsProvider = new ModBlockTagsProvider(output, event.getLookupProvider(), BAMusic.MOD_ID, helper);

        generator.addProvider(true, new ModItemModelProvider(output, BAMusic.MOD_ID, helper));
        generator.addProvider(true, new ModEnUsLangProvider(output, BAMusic.MOD_ID));
        generator.addProvider(true, new ModZhCnLangProvider(output, BAMusic.MOD_ID));
        generator.addProvider(true, new ModRecipeProvider(output));
        generator.addProvider(true, blockTagsProvider);
        generator.addProvider(true, new ModItemTagsProvider(output, event.getLookupProvider(), blockTagsProvider.contentsGetter(), BAMusic.MOD_ID, helper));



    }

}
