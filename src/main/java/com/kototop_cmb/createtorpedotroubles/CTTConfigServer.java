package com.kototop_cmb.createtorpedotroubles;

import net.createmod.catnip.config.ConfigBase;

public class CTTConfigServer extends ConfigBase {

    public final ConfigGroup launchers = group(0, "launchers", configLang.launchers);

    public final ConfigGroup bazooka = group(1, "bazooka", configLang.bazooka);

    public final ConfigFloat bazookaSpread = f(1.0f, 0.0f, 180.0f, "bazookaSpread", configLang.bazookaSpread);
    public final ConfigFloat bazookaRocketSpeed = f(75.0f, 0.0f, 1000.0f, "bazookaRocketSpeed", configLang.bazookaRocketSpeed);
    public final ConfigFloat bazookaTorpedoSpeed = f(25.0f, 0.0f, 1000.0f, "bazookaTorpedoSpeed", configLang.bazookaTorpedoSpeed);
    public final ConfigFloat bazookaBombSpeed = f(50.0f, 0.0f, 1000.0f, "bazookaBombSpeed", configLang.bazookaBombSpeed);
    public final ConfigFloat bazookaKnockback = f(0.5f, 0.0f, 100.0f, "bazookaKnockback", configLang.bazookaKnockback);
    public final ConfigInt bazookaCooldown = i(40, 1, 200, "bazookaCooldown", configLang.bazookaCooldown);
    public final ConfigInt bazookaBombCooldown = i(20, 1, 200, "bazookaBombCooldown", configLang.bazookaBombCooldown);

    public final ConfigGroup quadRocketLauncher = group(1, "quadRocketLauncher", configLang.quadRocketLauncher);

    public final ConfigFloat quadRocketLauncherSpread = f(2.5f, 0.0f, 180.0f, "quadRocketLauncherSpread", configLang.quadRocketLauncherSpread);
//    public final ConfigBool quadRocketLauncherContraptionSpread = b(true, "quadRocketLauncherContraptionSpread", configLang.quadRocketLauncherContraptionSpread);
    public final ConfigFloat quadRocketLauncherVelocity = f(75.0f, 0.0f, 1000.0f, "quadRocketLauncherVelocity", configLang.quadRocketLauncherVelocity);
    public final ConfigInt quadRocketLauncherCooldown = i(20, 1, 200, "quadRocketLauncherCooldown", configLang.quadRocketLauncherCooldown);

    public final ConfigGroup smallHolderLauncher = group(1, "smallHolderLauncher", configLang.smallHolderLauncher);

    public final ConfigFloat smallHolderSpread = f(1.25f, 0.0f, 180.0f, "smallHolderSpread", configLang.smallHolderSpread);
//    public final ConfigBool smallHolderContraptionSpread = b(true, "smallHolderContraptionSpread", configLang.smallHolderContraptionSpread);
    public final ConfigFloat smallHolderVelocity = f(25.0f, 0.0f, 1000.0f, "smallHolderVelocity", configLang.smallHolderVelocity);



    public final ConfigGroup munitions = group(0, "munitions", "Munitions");

    public final ConfigGroup smallRockets = group(1, "smallRockets", "Strike Rockets");

    public final ConfigFloat smallRocketsAcceleration = f(0.25f, 0.0f, 5.0f, "smallRocketsAcceleration", "Acceleration, m/tick^2");
    public final ConfigInt smallRocketsBurnTime = i(15, 5, 200, "smallRocketsBurnTime", "Burn time, ticks");
    public final ConfigInt smallRocketsNitroBoost = i(2, 1, 5, "smallRocketsNitroBoost", "Nitro fuel acceleration multiplier");
    public final ConfigBool exhaustDamage = b(true, "exhaustDamage", "Does rockets do damage when launched");

    @Override
    public String getName() {
        return "server";
    }

    private static class configLang {
        static final String launchers = "Launchers";

        static final String bazooka = "Debug Bazooka";

        static final String bazookaSpread = "Spread angle, degrees";
        static final String bazookaRocketSpeed = "Initial velocity for rockets fired, m/s";
        static final String bazookaTorpedoSpeed = "Initial velocity for torpedoes fired, m/s";
        static final String bazookaBombSpeed = "Initial velocity for bombs fired, m/s";
        static final String bazookaKnockback = "Knockback force applied to the player when firing";
        static final String bazookaCooldown = "Cooldown after firing rockets&torpedoes, ticks";
        static final String bazookaBombCooldown = "Cooldown after firing bombs, ticks";

        static final String quadRocketLauncher = "Quad Rocket Launcher";

        static final String quadRocketLauncherSpread = "Spread angle, degrees";
//        static final String quadRocketLauncherContraptionSpread = "If false, spread applies only to initial velocity";
        static final String quadRocketLauncherVelocity = "Initial velocity for rockets fired, m/s";
        static final String quadRocketLauncherCooldown = "Cooldown between firing, ticks";

        static final String smallHolderLauncher = "Small Munitions Holder";

        static final String smallHolderSpread = "Spread angle, degrees";
//        static final String smallHolderContraptionSpread = "If false, spread applies only to initial velocity";
        static final String smallHolderVelocity = "Initial velocity for rockets&torpedoes fired, m/s";

        static final String munitions = "Munitions";

        static final String smallRockets = "Strike Rockets";

        static final String smallRocketsAcceleration = "Acceleration, m/tick^2";
        static final String smallRocketsBurnTime = "Burn time, ticks";
        static final String smallRocketsNitroBoost = "Nitro fuel acceleration multiplier";
        static final String exhausDamage = "Exhaust damage";
    }
}