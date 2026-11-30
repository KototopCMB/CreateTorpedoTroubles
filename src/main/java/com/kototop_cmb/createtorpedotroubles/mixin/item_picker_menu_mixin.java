package com.kototop_cmb.createtorpedotroubles.mixin;

import com.kototop_cmb.createtorpedotroubles.client.ctt_creative_tab;

import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CreativeModeInventoryScreen.ItemPickerMenu.class)
public abstract class item_picker_menu_mixin {

    @Shadow
    protected abstract int getRowIndexForScroll(float scroll);

    @Inject(
            method = "scrollTo",
            at = @At("HEAD")
    )
    private void ctt$scrollTo(float scroll, CallbackInfo ci) {
        ctt_creative_tab.CURRENT_ROW = this.getRowIndexForScroll(scroll);
    }
}