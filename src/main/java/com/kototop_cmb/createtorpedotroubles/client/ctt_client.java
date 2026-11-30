package com.kototop_cmb.createtorpedotroubles.client;

import com.kototop_cmb.createtorpedotroubles.createtorpedotroubles;
import net.createmod.catnip.config.ui.BaseConfigScreen;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = createtorpedotroubles.MODID, dist = Dist.CLIENT)
public class ctt_client {

    public ctt_client(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::onLoadComplete);
    }

    private void onLoadComplete(FMLLoadCompleteEvent event) {
        ModContainer container = ModList.get().getModContainerById(createtorpedotroubles.MODID)
                .orElseThrow(() -> new IllegalStateException("CTT mod container missing on LoadComplete"));
        container.registerExtensionPoint(IConfigScreenFactory.class,
                (modCtr, screen) -> new BaseConfigScreen(screen, createtorpedotroubles.MODID));
    }
}