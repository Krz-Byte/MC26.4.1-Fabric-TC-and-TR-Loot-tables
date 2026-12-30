package com.krzbyte.tctrloottables;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.loader.api.FabricLoader;

import com.krzbyte.tctrloottables.loot.LootTableOverrideManager;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Path;

public class TctrLootTablesMod implements ModInitializer {
	public static final String MOD_ID = "tctrloottables";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ServerLifecycleEvents.SERVER_STARTED.register(server -> {
			Path configDir = FabricLoader.getInstance().getConfigDir().resolve(MOD_ID).resolve("loot_tables");
			LootTableOverrideManager.init(server, configDir);
			LOGGER.info("TC and TR Loot Tables initialized!");
		});
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
