package com.kototop_cmb.createtorpedotroubles.mixin;

import com.kototop_cmb.createtorpedotroubles.client.ctt_creative_tab;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.world.item.CreativeModeTab;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CreativeModeInventoryScreen.class)
public class creative_tab_render_mixin {

    @Shadow
    private static CreativeModeTab selectedTab;

    @Inject(
            method = "render",
            at = @At("TAIL")
    )
    private void ctt$renderBanners(GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        if (selectedTab != null && selectedTab == ctt_creative_tab.TAB_INSTANCE) {
            ctt_creative_tab.renderBanners(graphics, (CreativeModeInventoryScreen)(Object)this, mouseX, mouseY);
        }
    }
}