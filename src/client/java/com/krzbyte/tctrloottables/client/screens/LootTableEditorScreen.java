package com.krzbyte.tctrloottables.client.screens;

import com.krzbyte.tctrloottables.loot.LootTableEditorEntries;
import com.krzbyte.tctrloottables.loot.LootTableOverrideManager;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.MultiLineEditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;

public class LootTableEditorScreen extends Screen {
    private MultiLineEditBox jsonBox;
    private int currentIndex = 0;
    private Button lootTableButton;

    public LootTableEditorScreen() {
        super(Component.literal("Loot Table Editor"));
    }

    @Override
    protected void init() {
        this.jsonBox = MultiLineEditBox.builder()
                .setX(10)
                .setY(30)
                .setPlaceholder(Component.literal("Loot table JSON"))
                .setShowBackground(true)
                .setShowDecorations(true)
                .build(this.font, this.width - 20, this.height - 100, Component.literal("Loot table JSON"));
        addRenderableWidget(this.jsonBox);

        this.lootTableButton = Button.builder(Component.literal("Loot table: loading..."), button -> cycleLootTable())
                .bounds(10, 5, 300, 20)
                .build();
        addRenderableWidget(this.lootTableButton);

        addRenderableWidget(Button.builder(Component.literal("Save"), button -> save())
                .bounds(10, this.height - 30, 100, 20)
                .build());
        addRenderableWidget(Button.builder(Component.literal("Reload"), button -> reload())
                .bounds(120, this.height - 30, 100, 20)
                .build());
        addRenderableWidget(Button.builder(Component.literal("Close"), button -> onClose())
                .bounds(this.width - 110, this.height - 30, 100, 20)
                .build());

        loadCurrentLootTable();
    }

    private void cycleLootTable() {
        currentIndex = (currentIndex + 1) % LootTableEditorEntries.ENTRIES.size();
        loadCurrentLootTable();
    }

    private void loadCurrentLootTable() {
        ResourceKey<LootTable> key = LootTableEditorEntries.ENTRIES.get(currentIndex);
        this.lootTableButton.setMessage(Component.literal("Loot table: " + key.identifier()));
        LootTableOverrideManager manager = LootTableOverrideManager.INSTANCE;
        if (manager != null) {
            this.jsonBox.setValue(manager.getJson(key));
        } else {
            this.jsonBox.setValue("// Loot table manager not available. Open this screen in a single-player world.");
        }
    }

    private void save() {
        LootTableOverrideManager manager = LootTableOverrideManager.INSTANCE;
        if (manager == null) {
            return;
        }
        ResourceKey<LootTable> key = LootTableEditorEntries.ENTRIES.get(currentIndex);
        manager.setJson(key, this.jsonBox.getValue());
        manager.saveToDisk();
    }

    private void reload() {
        LootTableOverrideManager manager = LootTableOverrideManager.INSTANCE;
        if (manager == null) {
            return;
        }
        manager.loadFromDisk();
        loadCurrentLootTable();
    }
}
