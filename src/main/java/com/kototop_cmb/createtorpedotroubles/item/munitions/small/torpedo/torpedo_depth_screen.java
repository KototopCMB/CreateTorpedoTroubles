package com.kototop_cmb.createtorpedotroubles.item.munitions.small.torpedo;

import com.mojang.blaze3d.systems.RenderSystem;
import com.simibubi.create.foundation.gui.widget.ScrollInput;
import net.createmod.catnip.gui.element.GuiGameElement;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import rbasamoyai.createbigcannons.index.CBCGuiTextures;
import rbasamoyai.createbigcannons.munitions.fuzes.AbstractFuzeScreen;

public class torpedo_depth_screen extends AbstractFuzeScreen<torpedo_depth_container> {

    private static final int MIN_DEPTH = 1;
    private static final int MAX_DEPTH = 8;

    public torpedo_depth_screen(torpedo_depth_container menu, Inventory playerInv, Component title) {
        super(menu, playerInv, title);
    }

    @Override
    protected ScrollInput getScrollInput() {
        return new ScrollInput(this.leftPos + 36, this.topPos + 29, 102, 18)
                .withRange(MIN_DEPTH, MAX_DEPTH + 1)
                .calling(state -> {
                    this.lastUpdated = 0;
                    int depth = Mth.clamp(state, MIN_DEPTH, MAX_DEPTH);
                    this.setValue.titled(Component.translatable("gui.createtorpedotroubles.set_torpedo_depth.depth", depth));
                })
                .setState(Mth.clamp(this.menu.getValue(), MIN_DEPTH, MAX_DEPTH));
    }

    @Override
    public int getUpdateState() {
        return Mth.clamp(this.setValue.getState(), MIN_DEPTH, MAX_DEPTH);
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTicks, int mouseX, int mouseY) {
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);

        CBCGuiTextures.TIMED_FUZE_BG.render(graphics, this.leftPos, this.topPos);
        graphics.drawCenteredString(this.font, this.title, this.leftPos + this.imageWidth / 2 - 4, this.topPos + 3, 0xffffff);

        float progress = (float) (this.setValue.getState() - MIN_DEPTH) / (MAX_DEPTH - MIN_DEPTH);
        int selectorOffset = Math.round(progress * 100.0f);
        CBCGuiTextures.TIMED_FUZE_SELECTOR.render(graphics, this.leftPos + 34 + selectorOffset, this.topPos + 21);

        GuiGameElement.of(this.menu.getStackToRender())
                .<GuiGameElement.GuiItemRenderBuilder>at(this.leftPos + 185, this.topPos + 26, -200)
                .scale(5)
                .render(graphics);
    }
}