package com.kototop_cmb.createtorpedotroubles;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = createtorpedotroubles.MODID)
public class ctt_data_gen {

    @SubscribeEvent
    public static void onGatherData(GatherDataEvent event) {
        // Registrate автоматически сгенерирует теги из .tag()
    }
}