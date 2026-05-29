package cn.ncw.blue_archive_music.item;

import cn.ncw.blue_archive_music.BAMusic;
import cn.ncw.blue_archive_music.base.CommonVariable;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import static cn.ncw.blue_archive_music.sounds.BAModJukeboxSongs.JUKEBOX_SONGS;

public class BAModItems {

    public enum Properties {
        COMMON, UNCOMMON, RARE, EPIC;

        public Item.Properties getProperties() {
            return new Item.Properties().stacksTo(64).rarity(Rarity.valueOf(this.name()));
        }
    }

    public static Map<String, Item> MUSIC_DISC_ITEMS = new HashMap<>();

    static {
        for (String id : CommonVariable.BlueArchiveMusicIds) {
            MUSIC_DISC_ITEMS.put(id, registerItem(id, Item::new, new Item.Properties().stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(JUKEBOX_SONGS.get(id))));
        }

    }

    public static void initialize() {

        BAMusic.LOGGER.info("NCWMusic Items Loading...");
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
                .register(fabricCreativeModeTabOutput -> {

                    for (String id : CommonVariable.BlueArchiveMusicIds) {
                        fabricCreativeModeTabOutput.accept(MUSIC_DISC_ITEMS.get(id));
                    }

                });


    }

    private static Item registerItem(final String name, final Function<Item.Properties, Item> itemFactory, final Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BAMusic.MOD_ID, name));
        Item item = (Item) itemFactory.apply(properties.setId(key));
        if (item instanceof BlockItem blockItem) {
            blockItem.registerBlocks(Item.BY_BLOCK, item);
        }
        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }

}
