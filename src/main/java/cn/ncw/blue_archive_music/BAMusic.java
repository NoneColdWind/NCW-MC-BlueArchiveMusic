package cn.ncw.blue_archive_music;

import cn.ncw.blue_archive_music.base.CommonVariable;
import cn.ncw.blue_archive_music.item.ModItems;
import cn.ncw.blue_archive_music.sound.ModSoundEvents;
import com.mojang.logging.LogUtils;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(BAMusic.MOD_ID)
public class BAMusic {

    public static final String MOD_ID = "blue_archive_music";

    public static final Logger LOGGER = LogUtils.getLogger();

    public BAMusic(FMLJavaModLoadingContext context) {

        ModItems.registerItems();

        IEventBus modEventBus = context.getModEventBus();

        ModSoundEvents.soundEventDeferredRegister.register(modEventBus);
        ModItems.itemDeferredRegister.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(this);
        modEventBus.addListener(this::addCreative);

        LOGGER.info("BlueArchiveMusic Mod is loaded!");
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event)
    {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            for (String id : CommonVariable.BlueArchiveMusicIds) {
                event.accept(ModItems.BlueArchiveMusicDiscItems.get(id).get());
            }
        }
    }

}
