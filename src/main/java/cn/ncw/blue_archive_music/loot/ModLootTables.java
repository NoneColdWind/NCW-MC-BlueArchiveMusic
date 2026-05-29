package cn.ncw.blue_archive_music.loot;

import cn.ncw.blue_archive_music.BAMusic;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;

public class ModLootTables {

    public static ResourceKey<LootTable> CHEST_LOOT = ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(BAMusic.MOD_ID, "chests/test_loot"));


}
