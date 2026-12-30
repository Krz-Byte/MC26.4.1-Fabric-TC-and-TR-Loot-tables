package com.krzbyte.tctrloottables.client;

import com.krzbyte.tctrloottables.client.screens.LootTableEditorScreen;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;

public class TctrLootTablesModClient implements ClientModInitializer {
    private static final int GLFW_KEY_F8 = 297;
    private static KeyMapping openEditorKey;

    @Override
    public void onInitializeClient() {
        openEditorKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.tctrloottables.open_editor",
                InputConstants.Type.KEYBOARD,
                GLFW_KEY_F8,
                KeyMapping.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openEditorKey.consumeClick()) {
                client.setScreenAndShow(new LootTableEditorScreen());
            }
        });
    }
}
