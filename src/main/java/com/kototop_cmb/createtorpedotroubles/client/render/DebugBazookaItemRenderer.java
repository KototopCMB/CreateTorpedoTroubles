package com.kototop_cmb.createtorpedotroubles.client.render;

import com.kototop_cmb.createtorpedotroubles.item.interactive.debug_bazooka_item;
import com.mojang.blaze3d.vertex.PoseStack;
import com.simibubi.create.foundation.item.render.CustomRenderedItemModel;
import com.simibubi.create.foundation.item.render.CustomRenderedItemModelRenderer;
import com.simibubi.create.foundation.item.render.PartialItemModelRenderer;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

import net.neoforged.neoforge.client.IItemDecorator;

public class DebugBazookaItemRenderer extends CustomRenderedItemModelRenderer {

    @Override
    protected void render(ItemStack stack, CustomRenderedItemModel model, PartialItemModelRenderer renderer,
                          ItemDisplayContext transformType, PoseStack ms, MultiBufferSource buffer, int light, int overlay) {

        renderer.render(model.getOriginalModel(), light);

        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player != null) {
            ItemStack ammo = debug_bazooka_item.findAmmo(player);
            if (ammo != null) {
                if (ammo.is(debug_bazooka_item.SMALL_ROCKET_TAG) || ammo.is(debug_bazooka_item.SMALL_TORPEDO_TAG)) {
                    ms.pushPose();
                    ms.translate(0.0, 0.0, 0.0);
                    ms.scale(0.5f, 0.5f, 0.5f);
                    mc.getItemRenderer().renderStatic(ammo, ItemDisplayContext.NONE, light, overlay, ms, buffer, player.level(), 0);
                    ms.popPose();
                } else if (ammo.is(debug_bazooka_item.SMALL_BOMB_TAG)) {
                    ms.pushPose();
                    ms.translate(0.0, 0.0, (double) 8/16);
                    ms.scale(0.5f, 0.5f, 0.5f);
                    mc.getItemRenderer().renderStatic(ammo, ItemDisplayContext.NONE, light, overlay, ms, buffer, player.level(), 0);
                    ms.popPose();
                }
            }
        }
    }

    public static final IItemDecorator DECORATOR = (guiGraphics, font, stack, xOffset, yOffset) -> {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) return false;
        ItemStack ammo = debug_bazooka_item.findAmmo(player);
        if (ammo != null) {
            PoseStack poseStack = guiGraphics.pose();
            poseStack.pushPose();
            poseStack.translate(xOffset, yOffset + 8, 100.0F);
            poseStack.scale(0.5F, 0.5F, 0.5F);
            guiGraphics.renderItem(ammo, 0, 0);
            poseStack.popPose();
            return false;
        }
        return false;
    };
}