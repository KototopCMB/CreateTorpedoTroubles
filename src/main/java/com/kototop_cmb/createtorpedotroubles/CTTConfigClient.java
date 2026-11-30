package com.kototop_cmb.createtorpedotroubles;

import net.createmod.catnip.config.ConfigBase;

public class CTTConfigClient extends ConfigBase {

    public final ConfigGroup sounds = group(0, "sounds", configLang.sounds);

    public final ConfigFloat rocketEngineVolume = f(0.5f, 0.0f, 1.0f, "rocketEngineVolume", configLang.rocketEngineVolume);
    public final ConfigFloat rocketEngineMaxDistance = f(128.0f, 16.0f, 512.0f, "rocketEngineMaxDistance", configLang.rocketEngineMaxDistance);
    public final ConfigFloat rocketEngineMaxPitch = f(1.0f, 0.5f, 2.0f, "rocketEngineMaxPitch", configLang.rocketEngineMaxPitch);
    public final ConfigFloat rocketEngineMinPitch = f(0.5f, 0.25f, 1.0f, "rocketEngineMinPitch", configLang.rocketEngineMinPitch);

    @Override
    public String getName() {
        return "client";
    }

    private static class configLang {
        static final String sounds = "Sound Settings";
        static final String rocketEngineVolume = "Volume multiplier for rocket engine sound";
        static final String rocketEngineMaxDistance = "Approx distance for rocket engine sound";
        static final String rocketEngineMaxPitch = "Max pitch for rocket engine sound";
        static final String rocketEngineMinPitch = "Min pitch for rocket engine sound";
    }
}