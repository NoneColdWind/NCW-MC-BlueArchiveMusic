package cn.ncw.blue_archive_music.item;

import cn.ncw.blue_archive_music.BAMusic;
import cn.ncw.blue_archive_music.base.CommonVariable;
import cn.ncw.blue_archive_music.sound.ModSoundEvents;
import net.minecraft.world.item.*;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.Dictionary;
import java.util.Hashtable;

import static cn.ncw.blue_archive_music.base.CommonVariable.BlueArchiveMusicIds;
import static cn.ncw.blue_archive_music.base.CommonVariable.BlueArchiveMusicLength;

public class ModItems {

    public static Dictionary<String, RegistryObject<Item>> BlueArchiveMusicDiscItems = new Hashtable<>();

    public static final DeferredRegister<Item> itemDeferredRegister = DeferredRegister.create(ForgeRegistries.ITEMS, BAMusic.MOD_ID);

    static {
        for (String id : BlueArchiveMusicIds) {
            BlueArchiveMusicDiscItems.put(id, itemDeferredRegister.register(id, () -> new RecordItem(15, ModSoundEvents.BlueArchiveMusicSoundEvents.get(id), new Item.Properties().stacksTo(1).rarity(Rarity.RARE), BlueArchiveMusicLength.get(id))));
        }
    }

    public static void registerItems() {
        
    }

}
