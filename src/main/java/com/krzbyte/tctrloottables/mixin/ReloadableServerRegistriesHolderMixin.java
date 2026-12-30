package com.krzbyte.tctrloottables.mixin;

import com.krzbyte.tctrloottables.loot.LootTableOverrideManager;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.ReloadableServerRegistries;
import net.minecraft.world.level.storage.loot.LootTable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ReloadableServerRegistries.Holder.class)
public class ReloadableServerRegistriesHolderMixin {
    @Inject(method = "getLootTable", at = @At("HEAD"), cancellable = true)
    private void tctrloottables$getLootTable(ResourceKey<LootTable> key, CallbackInfoReturnable<LootTable> cir) {
        LootTableOverrideManager manager = LootTableOverrideManager.INSTANCE;
        if (manager != null) {
            LootTable override = manager.getOverride(key);
            if (override != null) {
                cir.setReturnValue(override);
            }
        }
    }
}
