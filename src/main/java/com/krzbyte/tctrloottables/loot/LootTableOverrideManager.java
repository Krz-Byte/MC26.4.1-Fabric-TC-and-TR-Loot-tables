package com.krzbyte.tctrloottables.loot;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.mojang.serialization.JsonOps;
import com.krzbyte.tctrloottables.TctrLootTablesMod;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.storage.loot.LootTable;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public final class LootTableOverrideManager {
    public static LootTableOverrideManager INSTANCE;

    private final Map<ResourceKey<LootTable>, LootTable> overrides = new HashMap<>();
    private MinecraftServer server;
    private Path configDir;

    public static void init(MinecraftServer server, Path configDir) {
        INSTANCE = new LootTableOverrideManager(server, configDir);
        INSTANCE.loadFromDisk();
    }

    private LootTableOverrideManager(MinecraftServer server, Path configDir) {
        this.server = server;
        this.configDir = configDir;
    }

    public LootTable getOverride(ResourceKey<LootTable> key) {
        return overrides.get(key);
    }

    public boolean hasOverride(ResourceKey<LootTable> key) {
        return overrides.containsKey(key);
    }

    public void clearOverride(ResourceKey<LootTable> key) {
        overrides.remove(key);
    }

    public LootTable getCurrentLootTable(ResourceKey<LootTable> key) {
        LootTable override = overrides.get(key);
        if (override != null) {
            return override;
        }
        return server.reloadableRegistries().getLootTable(key);
    }

    public String getJson(ResourceKey<LootTable> key) {
        LootTable table = getCurrentLootTable(key);
        RegistryOps<JsonElement> ops = RegistryOps.create(JsonOps.INSTANCE, server.registryAccess());
        return LootTable.DIRECT_CODEC.encodeStart(ops, table)
                .result()
                .map(JsonElement::toString)
                .orElse("{}");
    }

    public void setJson(ResourceKey<LootTable> key, String json) {
        RegistryOps<JsonElement> ops = RegistryOps.create(JsonOps.INSTANCE, server.registryAccess());
        JsonElement element = JsonParser.parseString(json);
        LootTable.DIRECT_CODEC.parse(ops, element)
                .result()
                .ifPresent(table -> overrides.put(key, table));
    }

    public void loadFromDisk() {
        overrides.clear();
        if (configDir == null || !Files.isDirectory(configDir)) {
            return;
        }
        try (var stream = Files.list(configDir)) {
            stream.filter(p -> p.toString().endsWith(".json")).forEach(path -> {
                try {
                    String fileName = path.getFileName().toString();
                    String id = fileName.substring(0, fileName.length() - ".json".length());
                    Identifier identifier = Identifier.tryParse(id);
                    if (identifier == null) {
                        return;
                    }
                    ResourceKey<LootTable> key = ResourceKey.create(net.minecraft.core.registries.Registries.LOOT_TABLE, identifier);
                    String json = Files.readString(path);
                    setJson(key, json);
                } catch (IOException e) {
                    TctrLootTablesMod.LOGGER.error("Failed to load loot table override from {}", path, e);
                }
            });
        } catch (IOException e) {
            TctrLootTablesMod.LOGGER.error("Failed to list loot table overrides in {}", configDir, e);
        }
    }

    public void saveToDisk() {
        if (configDir == null) {
            return;
        }
        try {
            Files.createDirectories(configDir);
            for (Map.Entry<ResourceKey<LootTable>, LootTable> entry : overrides.entrySet()) {
                Identifier id = entry.getKey().identifier();
                String fileName = id.toString().replace(':', '/') + ".json";
                Path path = configDir.resolve(fileName);
                Files.createDirectories(path.getParent());
                RegistryOps<JsonElement> ops = RegistryOps.create(JsonOps.INSTANCE, server.registryAccess());
                String json = LootTable.DIRECT_CODEC.encodeStart(ops, entry.getValue())
                        .result()
                        .map(JsonElement::toString)
                        .orElse("{}");
                Files.writeString(path, json);
            }
        } catch (IOException e) {
            TctrLootTablesMod.LOGGER.error("Failed to save loot table overrides to {}", configDir, e);
        }
    }
}
