package com.kototop_cmb.createtorpedotroubles.client;

import com.kototop_cmb.createtorpedotroubles.createtorpedotroubles;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.VersionChecker;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;

@EventBusSubscriber(modid = createtorpedotroubles.MODID, value = Dist.CLIENT)
public class UpdateCheckHandler {

    private static boolean pending = false;
    private static boolean notified = false;
    private static int ticks = 0;

    @SubscribeEvent
    public static void onClientLogin(ClientPlayerNetworkEvent.LoggingIn event) {
        if (notified) return;
        pending = true;
        ticks = 0;
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        if (!pending || notified) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;

        ticks++;
        if (ticks < 60) return;

        ModList.get().getModContainerById(createtorpedotroubles.MODID).ifPresent(container -> {
            VersionChecker.CheckResult result = VersionChecker.getResult(container.getModInfo());
            VersionChecker.Status status = result.status();

            if (status == VersionChecker.Status.PENDING) {
                if (ticks < 20 * 30) {
                    return;
                }
                pending = false;
                return;
            }

            pending = false;
            notified = true;

            if (status == VersionChecker.Status.OUTDATED || status == VersionChecker.Status.BETA_OUTDATED) {
                String current = container.getModInfo().getVersion().toString();
                String latest = result.target() != null ? result.target().toString() : "?";
                String url = result.url() != null ? result.url() : "";

                MutableComponent message = Component.literal("[CTT] ")
                        .withStyle(ChatFormatting.GOLD, ChatFormatting.BOLD)
                        .append(Component.translatable("message.createtorpedotroubles.update_available", current, latest)
                                .withStyle(ChatFormatting.YELLOW));

                mc.player.displayClientMessage(message, false);

                if (!url.isEmpty()) {
                    MutableComponent link = Component.translatable("message.createtorpedotroubles.update_link")
                            .withStyle(style -> style
                                    .withColor(ChatFormatting.AQUA)
                                    .withUnderlined(true)
                                    .withClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, url)));
                    mc.player.displayClientMessage(link, false);
                }
            }
        });
    }
}