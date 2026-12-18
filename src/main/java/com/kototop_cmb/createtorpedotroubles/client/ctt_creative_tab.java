package com.kototop_cmb.createtorpedotroubles.client;

import com.kototop_cmb.createtorpedotroubles.createtorpedotroubles;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import foundry.veil.api.client.color.Color;
import foundry.veil.api.client.color.Colorc;
import org.joml.Matrix4f;
import org.joml.Vector3f;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.ArrayList;
import java.util.List;

public class ctt_creative_tab {

    public static CreativeModeTab TAB_INSTANCE;
    public static int CURRENT_ROW = 0;

    public static final ResourceLocation BANNER_MUNITIONS = createtorpedotroubles.resource("creative_tab/banner_munitions");
    public static final ResourceLocation BANNER_LAUNCHERS = createtorpedotroubles.resource("creative_tab/banner_launchers");
    public static final ResourceLocation BANNER_BLOCKS = createtorpedotroubles.resource("creative_tab/banner_blocks");
    public static final ResourceLocation BANNER_PARTS = createtorpedotroubles.resource("creative_tab/banner_parts");
    public static final ResourceLocation BANNER_COMPONENTS = createtorpedotroubles.resource("creative_tab/banner_components");

    public static final Map<String, Section> SECTIONS = new LinkedHashMap<>();
    public static final Map<String, Integer> SECTION_Y_VALUES = new LinkedHashMap<>();

    public record Section(String name, ResourceLocation banner, Colorc textColor) {}

    public static void init() {
        SECTIONS.put("munitions", new Section("Munitions", BANNER_MUNITIONS, new Color(0xffeb8c)));
        SECTIONS.put("launchers", new Section("Launchers", BANNER_LAUNCHERS, new Color(0xffeb8c)));
        SECTIONS.put("blocks", new Section("Blocks", BANNER_BLOCKS, new Color(0xffeb8c)));
        SECTIONS.put("parts", new Section("Parts", BANNER_PARTS, new Color(0xffeb8c)));
        SECTIONS.put("components", new Section("Components", BANNER_COMPONENTS, new Color(0xffeb8c)));
    }

    public static CreativeModeTab create() {
        TAB_INSTANCE = CreativeModeTab.builder()
                .title(Component.translatable("itemGroup.createtorpedotroubles.munitions"))
                .icon(() -> new ItemStack(createtorpedotroubles.SMALL_HE_ROCKET.get()))
                .displayItems((params, output) -> {
                })
                .build();
        return TAB_INSTANCE;
    }

    public static void processItems(Consumer<ItemStack> displayItems, Consumer<ItemStack> searchItems) {
        SECTION_Y_VALUES.clear();

        List<ItemStack> items = new ArrayList<>();

        int y = 0;

        for (int i = 0; i < 9; i++) items.add(ItemStack.EMPTY);
        SECTION_Y_VALUES.put("munitions", y++);

        items.add(new ItemStack(createtorpedotroubles.SMALL_HE_ROCKET.get()));
        items.add(new ItemStack(createtorpedotroubles.SMALL_APHE_ROCKET.get()));
        items.add(new ItemStack(createtorpedotroubles.SMALL_NETHERSTEEL_ROCKET.get()));
        items.add(new ItemStack(createtorpedotroubles.SMALL_SHRAPNEL_ROCKET.get()));
        items.add(new ItemStack(createtorpedotroubles.SMALL_LIQUID_ROCKET.get()));
        items.add(new ItemStack(createtorpedotroubles.SMALL_SMOKE_ROCKET.get()));
        for (int i = 0; i < 3; i++) items.add(ItemStack.EMPTY);
        y++;

        items.add(new ItemStack(createtorpedotroubles.SMALL_HE_TORPEDO.get()));
        for (int i = 0; i < 8; i++) items.add(ItemStack.EMPTY);
        y++;

        items.add(new ItemStack(createtorpedotroubles.SMALL_HE_BOMB.get()));
        items.add(new ItemStack(createtorpedotroubles.SMALL_APHE_BOMB.get()));
        items.add(new ItemStack(createtorpedotroubles.SMALL_SHRAPNEL_BOMB.get()));
        items.add(new ItemStack(createtorpedotroubles.SMALL_LIQUID_BOMB.get()));
        items.add(new ItemStack(createtorpedotroubles.SMALL_SMOKE_BOMB.get()));
        for (int i = 0; i < 4; i++) items.add(ItemStack.EMPTY);
        y++;

        items.add(new ItemStack(createtorpedotroubles.NITRO_ROCKET_FUEL.get()));
        items.add(new ItemStack(net.minecraft.core.registries.BuiltInRegistries.ITEM.get(
                ResourceLocation.parse("createbigcannons:impact_fuze"))));
        items.add(new ItemStack(net.minecraft.core.registries.BuiltInRegistries.ITEM.get(
                ResourceLocation.parse("createbigcannons:timed_fuze"))));
        items.add(new ItemStack(net.minecraft.core.registries.BuiltInRegistries.ITEM.get(
                ResourceLocation.parse("createbigcannons:proximity_fuze"))));
        items.add(new ItemStack(net.minecraft.core.registries.BuiltInRegistries.ITEM.get(
                ResourceLocation.parse("createbigcannons:delayed_impact_fuze"))));
        items.add(new ItemStack(net.minecraft.core.registries.BuiltInRegistries.ITEM.get(
                ResourceLocation.parse("createbigcannons:inertia_fuze"))));
        items.add(new ItemStack(net.minecraft.core.registries.BuiltInRegistries.ITEM.get(
                ResourceLocation.parse("createbigcannons:delayed_inertia_fuze"))));
        for (int i = 0; i < 2; i++) items.add(ItemStack.EMPTY);
        y++;

        for (int i = 0; i < 9; i++) items.add(ItemStack.EMPTY);
        SECTION_Y_VALUES.put("launchers", y++);

        items.add(new ItemStack(createtorpedotroubles.SMALL_MUNITIONS_HOLDER_ITEM.get()));
        items.add(new ItemStack(createtorpedotroubles.SMALL_MUNITIONS_CONNECTOR.get()));
        items.add(new ItemStack(createtorpedotroubles.QUAD_ROCKET_LAUNCHER_BLOCK_ITEM.get()));
        items.add(new ItemStack(createtorpedotroubles.DEBUG_BAZOOKA.get()));
        for (int i = 0; i < 5; i++) items.add(ItemStack.EMPTY);
        y++;

        for (int i = 0; i < 9; i++) items.add(ItemStack.EMPTY);
        SECTION_Y_VALUES.put("blocks", y++);

        items.add(new ItemStack(createtorpedotroubles.AIR_INTAKE_ITEM.get()));
        for (int i = 0; i < 8; i++) items.add(ItemStack.EMPTY);
        y++;

        for (int i = 0; i < 9; i++) items.add(ItemStack.EMPTY);
        SECTION_Y_VALUES.put("parts", y++);

        items.add(new ItemStack(createtorpedotroubles.SMALL_HE_WARHEAD.get()));
        items.add(new ItemStack(createtorpedotroubles.SMALL_APHE_WARHEAD.get()));
        items.add(new ItemStack(createtorpedotroubles.SMALL_SHRAPNEL_WARHEAD.get()));
        items.add(new ItemStack(createtorpedotroubles.SMALL_LIQUID_WARHEAD.get()));
        items.add(new ItemStack(createtorpedotroubles.SMALL_SMOKE_WARHEAD.get()));
        for (int i = 0; i < 4; i++) items.add(ItemStack.EMPTY);
        y++;

        items.add(new ItemStack(createtorpedotroubles.SMALL_SOLID_FUEL_TANK.get()));
        items.add(new ItemStack(createtorpedotroubles.SMALL_AIR_TANK.get()));
        items.add(new ItemStack(createtorpedotroubles.SMALL_ROCKET_FINS.get()));
        items.add(new ItemStack(createtorpedotroubles.SMALL_TORPEDO_THRUSTER.get()));
        items.add(new ItemStack(createtorpedotroubles.SMALL_BOMB_FINS.get()));
        for (int i = 0; i < 4; i++) items.add(ItemStack.EMPTY);
        y++;

        for (int i = 0; i < 9; i++) items.add(ItemStack.EMPTY);
        SECTION_Y_VALUES.put("components", y++);

        items.add(new ItemStack(createtorpedotroubles.COAL_DUST.get()));
        items.add(new ItemStack(createtorpedotroubles.RAW_ROCKET_FUEL.get()));
        items.add(new ItemStack(createtorpedotroubles.SOLID_ROCKET_FUEL.get()));
        items.add(new ItemStack(createtorpedotroubles.SQUARE_IRON_SHEET.get()));
        items.add(new ItemStack(createtorpedotroubles.LONG_IRON_SHEET.get()));
        items.add(new ItemStack(createtorpedotroubles.LONG_IRON_SHEET_PACK.get()));
        items.add(new ItemStack(createtorpedotroubles.LAUNCH_TUBE.get()));
        items.add(new ItemStack(createtorpedotroubles.BRASS_WIRE.get()));
        items.add(new ItemStack(createtorpedotroubles.IRON_BASE_SMALL_WARHEAD.get()));
        for (int i = 0; i < 0; i++) items.add(ItemStack.EMPTY);

        for (ItemStack stack : items) {
            displayItems.accept(stack);
            if (!stack.isEmpty()) {
                searchItems.accept(stack);
            }
        }
    }

    public static void renderBanners(GuiGraphics graphics, CreativeModeInventoryScreen screen, int mouseX, int mouseY) {
        PoseStack ps = graphics.pose();
        ps.pushPose();
        RenderSystem.enableDepthTest();
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        int left = screen.getGuiLeft() + 8;
        int top = screen.getGuiTop() + 17;
        ps.translate(left, top, 0);

        for (Map.Entry<String, Section> entry : SECTIONS.entrySet()) {
            Section section = entry.getValue();
            int yValue = SECTION_Y_VALUES.getOrDefault(entry.getKey(), 0);
            int sectionRow = yValue - CURRENT_ROW;

            if (sectionRow >= 0 && sectionRow <= 4) {
                int x = 0;
                int y = sectionRow * 18;
                int w = 162;
                int h = 18;

                graphics.blitSprite(section.banner(), x, y, w, h);

                Font font = Minecraft.getInstance().font;
                Component text = Component.literal(section.name());
                int textWidth = font.width(text);
                Colorc background = new Color(0x00, 0x00, 0x00, 0x00);
                graphics.fill(x + 2, y + 2, x + textWidth + 8, y + h - 2, background.argb());
                Colorc light = section.textColor();
                Colorc dark = light.darken(0.2F, new Color());
                drawAuraText(graphics, text, dark.argb(), light.argb(), x + 5, y + 5);
            }
        }

        ps.popPose();
        RenderSystem.disableDepthTest();
    }

    private static void drawAuraText(GuiGraphics graphics, Component text, int color1, int color2, int x, int y) {
        Font font = Minecraft.getInstance().font;
        Window window = Minecraft.getInstance().getWindow();
        float scale = (float) window.getGuiScale();
        graphics.drawString(font, text, x, y, color1, true);
        PoseStack ps = graphics.pose();
        ps.pushPose();
        ps.translate(0.0F, 0.0F, 1.0F);
        Matrix4f pose = ps.last().copy().pose();
        Vector3f position = pose.transformPosition(new Vector3f((float) x, (float) y, 0.0F));
        float textEndX = (float) (x + font.width(text));
        float textEndY = (float) y;
        Vector3f corner = pose.transformPosition(new Vector3f(textEndX, textEndY + 9.0F / 1.8F, 0.0F));
        position.mul(scale);
        corner.mul(scale);
        int height = (int) (corner.y - position.y);
        int width = (int) (corner.x - position.x);
        RenderSystem.enableScissor((int) position.x, window.getHeight() - (int) position.y - height, width, height);
        graphics.drawString(font, text, x, y, color2, false);
        RenderSystem.disableScissor();
        ps.popPose();
    }
}