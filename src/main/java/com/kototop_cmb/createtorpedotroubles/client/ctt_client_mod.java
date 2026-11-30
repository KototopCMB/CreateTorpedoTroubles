package com.kototop_cmb.createtorpedotroubles.client;

import com.kototop_cmb.createtorpedotroubles.client.render.quad_rocket_launcher_renderer;
import com.kototop_cmb.createtorpedotroubles.client.render.small_munitions_holder_renderer;
import com.kototop_cmb.createtorpedotroubles.index.ctt_block_entity_types;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(value = Dist.CLIENT, modid = com.kototop_cmb.createtorpedotroubles.createtorpedotroubles.MODID)
public class ctt_client_mod {

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ctt_block_entity_types.SMALL_MUNITIONS_HOLDER.get(),
                small_munitions_holder_renderer::new);
        event.registerBlockEntityRenderer(ctt_block_entity_types.QUAD_ROCKET_LAUNCHER.get(),
                quad_rocket_launcher_renderer::new);
    }
}