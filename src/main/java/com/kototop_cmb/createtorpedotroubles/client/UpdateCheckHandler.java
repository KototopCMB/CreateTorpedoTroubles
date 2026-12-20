package com.kototop_cmb.createtorpedotroubles.client;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.kototop_cmb.createtorpedotroubles.createtorpedotroubles;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import org.apache.maven.artifact.versioning.DefaultArtifactVersion;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = createtorpedotroubles.MODID, value = Dist.CLIENT)
public class UpdateCheckHandler {

    private static final String UPDATE_JSON_URL =
            "https://raw.githubusercontent.com/KototopCMB/CreateTorpedoTroubles/main/updates.json";
    private static final String MC_VERSION = "1.21.1";

    private static volatile boolean checkStarted = false;
    private static volatile boolean checkFinished = false;
    private static volatile boolean updateAvailable = false;
    private static volatile String latestVersion = null;
    private static volatile String homepage = "https://modrinth.com/mod/create-torpedo-troubles";

    private static boolean messagePending = false;
    private static int ticks = 0;

    @SubscribeEvent
    public static void onClientLogin(ClientPlayerNetworkEvent.LoggingIn event) {
        if (checkStarted) return;
        checkStarted = true;
        ticks = 0;

        CompletableFuture.runAsync(() -> {
            try {
                HttpClient client = HttpClient.newBuilder()
                        .connectTimeout(Duration.ofSeconds(10))
                        .followRedirects(HttpClient.Redirect.NORMAL)
                        .build();

                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(UPDATE_JSON_URL))
                        .timeout(Duration.ofSeconds(10))
                        .header("User-Agent", "CreateTorpedoTroubles-UpdateChecker")
                        .GET()
                        .build();

                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                if (response.statusCode() != 200) {
                    createtorpedotroubles.LOGGER.warn("[CTT UpdateCheck] HTTP status: {}", response.statusCode());
                    checkFinished = true;
                    return;
                }

                JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();

                if (json.has("homepage") && !json.get("homepage").isJsonNull()) {
                    homepage = json.get("homepage").getAsString();
                }

                if (json.has("promos") && json.get("promos").isJsonObject()) {
                    JsonObject promos = json.getAsJsonObject("promos");
                    String keyLatest = MC_VERSION + "-latest";
                    String keyRecommended = MC_VERSION + "-recommended";

                    if (promos.has(keyLatest) && !promos.get(keyLatest).isJsonNull()) {
                        latestVersion = promos.get(keyLatest).getAsString();
                    } else if (promos.has(keyRecommended) && !promos.get(keyRecommended).isJsonNull()) {
                        latestVersion = promos.get(keyRecommended).getAsString();
                    }
                }

                String currentVersion = ModList.get()
                        .getModContainerById(createtorpedotroubles.MODID)
                        .map(c -> c.getModInfo().getVersion().toString())
                        .orElse("unknown");

                createtorpedotroubles.LOGGER.info("[CTT UpdateCheck] current={}, latest={}", currentVersion, latestVersion);

                if (latestVersion != null && isNewerVersion(latestVersion, currentVersion)) {
                    updateAvailable = true;
                    messagePending = true;
                }
            } catch (Exception e) {
                createtorpedotroubles.LOGGER.warn("[CTT UpdateCheck] Failed to check updates", e);
            } finally {
                checkFinished = true;
            }
        });
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        if (!messagePending || !updateAvailable) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;

        ticks++;
        if (ticks < 60) return;

        messagePending = false;

        String currentVersion = ModList.get()
                .getModContainerById(createtorpedotroubles.MODID)
                .map(c -> c.getModInfo().getVersion().toString())
                .orElse("unknown");

        MutableComponent message1 = Component.literal("[CTT] ")
                .withStyle(ChatFormatting.GOLD, ChatFormatting.BOLD)
                .append(Component.translatable("message.createtorpedotroubles.update_available1")
                        .withStyle(ChatFormatting.YELLOW));

        MutableComponent message2 = (Component.translatable("message.createtorpedotroubles.update_available2", currentVersion)
                        .withStyle(ChatFormatting.RED)).append((Component.translatable("message.createtorpedotroubles.update_available3", latestVersion)
                        .withStyle(ChatFormatting.GREEN)));

        mc.player.displayClientMessage(message1, false);
        mc.player.displayClientMessage(message2, false);

        if (homepage != null && !homepage.isEmpty()) {
            MutableComponent link = Component.translatable("message.createtorpedotroubles.update_link")
                    .withStyle(style -> style
                            .withColor(ChatFormatting.AQUA)
                            .withUnderlined(true)
                            .withClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, homepage)));
            mc.player.displayClientMessage(link, false);
        }
    }

    private static boolean isNewerVersion(String latest, String current) {
        try {
            DefaultArtifactVersion latestV = new DefaultArtifactVersion(latest);
            DefaultArtifactVersion currentV = new DefaultArtifactVersion(current);
            return latestV.compareTo(currentV) > 0;
        } catch (Exception e) {
            return !latest.equalsIgnoreCase(current);
        }
    }
}