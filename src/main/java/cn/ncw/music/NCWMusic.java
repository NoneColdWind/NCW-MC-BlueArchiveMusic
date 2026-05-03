package cn.ncw.music;

import cn.ncw.music.item.NCWModItems;
import cn.ncw.music.sounds.NCWModJukeboxSongs;
import cn.ncw.music.sounds.NCWModSoundEvents;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NCWMusic implements ModInitializer {
	public static final String MOD_ID = "ncw_music";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		NCWModSoundEvents.initialize();
		NCWModJukeboxSongs.initialize();
		NCWModItems.initialize();
		LOGGER.info("Hello Fabric world!");
	}
}