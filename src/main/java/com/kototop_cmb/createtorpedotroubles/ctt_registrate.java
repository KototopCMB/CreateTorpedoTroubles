package com.kototop_cmb.createtorpedotroubles;

import com.simibubi.create.foundation.data.CreateRegistrate;
import net.minecraft.resources.ResourceLocation;

public class ctt_registrate {

    public static final CreateRegistrate REGISTRATE = CreateRegistrate.create(createtorpedotroubles.MODID);

    public static ResourceLocation resource(String path) {
        return ResourceLocation.fromNamespaceAndPath(createtorpedotroubles.MODID, path);
    }
}