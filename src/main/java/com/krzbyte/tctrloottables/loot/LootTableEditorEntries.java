package com.krzbyte.tctrloottables.loot;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;

import java.util.List;

public final class LootTableEditorEntries {
    public static final List<ResourceKey<LootTable>> ENTRIES = List.of(
            key("archaeology/desert_pyramid"),
            key("archaeology/desert_well"),
            key("archaeology/ocean_ruin_cold"),
            key("archaeology/ocean_ruin_warm"),
            key("archaeology/trail_ruins_common"),
            key("archaeology/trail_ruins_rare"),
            key("chests/trial_chambers/reward"),
            key("chests/trial_chambers/reward_common"),
            key("chests/trial_chambers/reward_rare"),
            key("chests/trial_chambers/reward_unique"),
            key("chests/trial_chambers/reward_ominous"),
            key("chests/trial_chambers/reward_ominous_common"),
            key("chests/trial_chambers/reward_ominous_rare"),
            key("chests/trial_chambers/reward_ominous_unique")
    );

    private static ResourceKey<LootTable> key(String path) {
        return ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath("minecraft", path));
    }

    private LootTableEditorEntries() {
    }
}
