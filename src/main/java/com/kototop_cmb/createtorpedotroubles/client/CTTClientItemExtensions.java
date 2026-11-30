package com.kototop_cmb.createtorpedotroubles.client;

import com.kototop_cmb.createtorpedotroubles.client.render.DebugBazookaItemRenderer;
import com.kototop_cmb.createtorpedotroubles.createtorpedotroubles;
import com.simibubi.create.foundation.item.render.SimpleCustomRenderer;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;

public class CTTClientItemExtensions {

    public static IClientItemExtensions createDebugBazooka() {
        return SimpleCustomRenderer.create(createtorpedotroubles.DEBUG_BAZOOKA.get(), new DebugBazookaItemRenderer());
    }
}