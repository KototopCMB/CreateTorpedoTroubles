package com.kototop_cmb.createtorpedotroubles.client.render;

import com.kototop_cmb.createtorpedotroubles.createtorpedotroubles;
import com.kototop_cmb.createtorpedotroubles.index.ctt_data_components;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.RegisterItemDecorationsEvent;

import static com.kototop_cmb.createtorpedotroubles.createtorpedotroubles.INCOMPLETE_SMALL_SOLID_FUEL_TANK_NITRO;
import static com.kototop_cmb.createtorpedotroubles.createtorpedotroubles.SMALL_SOLID_FUEL_TANK_NITRO;

@net.neoforged.fml.common.EventBusSubscriber(value = Dist.CLIENT, modid = createtorpedotroubles.MODID)
public class ctt_item_decorators {

    private static net.minecraft.world.item.ItemStack getNitroIcon() {
        return new net.minecraft.world.item.ItemStack(createtorpedotroubles.NITRO_MARK.get());
    }

    @SubscribeEvent
    public static void onRegisterDecorators(RegisterItemDecorationsEvent event) {
        event.register(createtorpedotroubles.SMALL_HE_ROCKET.get(),
                (guiGraphics, font, stack, xOffset, yOffset) -> renderNitroOverlay(guiGraphics, stack, xOffset, yOffset));
        event.register(createtorpedotroubles.SMALL_SHRAPNEL_ROCKET.get(),
                (guiGraphics, font, stack, xOffset, yOffset) -> renderNitroOverlay(guiGraphics, stack, xOffset, yOffset));
        event.register(createtorpedotroubles.SMALL_SMOKE_ROCKET.get(),
                (guiGraphics, font, stack, xOffset, yOffset) -> renderNitroOverlay(guiGraphics, stack, xOffset, yOffset));
        event.register(createtorpedotroubles.SMALL_LIQUID_ROCKET.get(),
                (guiGraphics, font, stack, xOffset, yOffset) -> renderNitroOverlay(guiGraphics, stack, xOffset, yOffset));
        event.register(createtorpedotroubles.SMALL_APHE_ROCKET.get(),
                (guiGraphics, font, stack, xOffset, yOffset) -> renderNitroOverlay(guiGraphics, stack, xOffset, yOffset));
        event.register(createtorpedotroubles.SMALL_NETHERSTEEL_ROCKET.get(),
                (guiGraphics, font, stack, xOffset, yOffset) -> renderNitroOverlay(guiGraphics, stack, xOffset, yOffset));
        event.register(SMALL_SOLID_FUEL_TANK_NITRO.get(),
                (guiGraphics, font, stack, xOffset, yOffset) -> renderNitroOverlay(guiGraphics, stack, xOffset, yOffset));
        event.register(INCOMPLETE_SMALL_SOLID_FUEL_TANK_NITRO.get(),
                (guiGraphics, font, stack, xOffset, yOffset) -> renderNitroOverlay(guiGraphics, stack, xOffset, yOffset));
    }

    private static boolean renderNitroOverlay(GuiGraphics guiGraphics, net.minecraft.world.item.ItemStack stack, int xOffset, int yOffset) {
        if (stack.has(ctt_data_components.NITRO_FUEL.get()) &&
                Boolean.TRUE.equals(stack.get(ctt_data_components.NITRO_FUEL.get())) || stack.is(SMALL_SOLID_FUEL_TANK_NITRO.get()) || stack.is(INCOMPLETE_SMALL_SOLID_FUEL_TANK_NITRO.get())) {
            PoseStack poseStack = guiGraphics.pose();
            poseStack.pushPose();
            poseStack.translate(xOffset, yOffset, 0.0F);
            guiGraphics.renderItem(getNitroIcon(), 0, 0);
            poseStack.popPose();
            return true;
        }
        return false;
    }
}