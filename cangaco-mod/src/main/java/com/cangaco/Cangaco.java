package com.cangaco;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Cangaco implements ModInitializer {
	public static final String MOD_ID = "cangaco";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final int SEA_LEVEL = 10;

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	@Override
	public void onInitialize() {
		ModBlocks.initialize();
		ModItems.initialize();
		CangaceiroEquipment.register();
		LOGGER.info("Cangaço carregado. Vida longa ao sertão!");
	}
}
