package com.kototop_cmb.createtorpedotroubles.client;

import com.kototop_cmb.createtorpedotroubles.client.render.DebugBazookaItemRenderer;
import com.kototop_cmb.createtorpedotroubles.client.sounds.RocketEngineSoundInstance;
import com.kototop_cmb.createtorpedotroubles.createtorpedotroubles;
import com.kototop_cmb.createtorpedotroubles.item.interactive.debug_bazooka_item;
import com.kototop_cmb.createtorpedotroubles.item.munitions.small.bomb.small_aphe_bomb_item;
import com.kototop_cmb.createtorpedotroubles.item.munitions.small.bomb.small_he_bomb_item;
import com.kototop_cmb.createtorpedotroubles.item.munitions.small.bomb.small_liquid_bomb_item;
import com.kototop_cmb.createtorpedotroubles.item.munitions.small.bomb.small_shrapnel_bomb_item;
import com.kototop_cmb.createtorpedotroubles.item.munitions.small.bomb.small_smoke_bomb_item;
import com.kototop_cmb.createtorpedotroubles.item.munitions.small.rocket.*;
import com.kototop_cmb.createtorpedotroubles.item.munitions.small.torpedo.small_he_torpedo_item;
import com.kototop_cmb.createtorpedotroubles.munition.small.rocket.small_rocket_projectile;
import com.simibubi.create.foundation.item.ItemDescription;
import com.simibubi.create.foundation.item.TooltipModifier;
import net.createmod.catnip.lang.FontHelper;

import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterItemDecorationsEvent;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

@EventBusSubscriber(value = Dist.CLIENT, modid = createtorpedotroubles.MODID)
public class ctt_client_events {

    private static TooltipModifier smallHeRocketModifier;
    private static TooltipModifier smallShrapnelRocketModifier;
    private static TooltipModifier smallSmokeRocketModifier;
    private static TooltipModifier smallLiquidRocketModifier;
    private static TooltipModifier smallApheRocketModifier;
    private static TooltipModifier smallNethersteelRocketModifier;
    private static TooltipModifier smallHeBombModifier;
    private static TooltipModifier smallShrapnelBombModifier;
    private static TooltipModifier smallSmokeBombModifier;
    private static TooltipModifier smallLiquidBombModifier;
    private static TooltipModifier smallApheBombModifier;
    private static TooltipModifier smallHeTorpedoModifier;
    private static TooltipModifier smallExplosiveWarheadModifier;
    private static TooltipModifier smallShrapnelWarheadModifier;
    private static TooltipModifier smallSmokeWarheadModifier;
    private static TooltipModifier smallLiquidWarheadModifier;
    private static TooltipModifier smallApheWarheadModifier;
    private static TooltipModifier debugBazookaModifier;
    private static TooltipModifier smallMunitionsConnectorModifier;
    private static TooltipModifier quadRocketLauncherModifier;
    private static TooltipModifier airIntakeItemModifier;
    private static TooltipModifier brassWireModifier;
    private static TooltipModifier smallSolidFuelTankNitroModifier;
    private static TooltipModifier incompleteSmallSolidFuelTankNitroModifier;
    private static TooltipModifier rawRocketFuelModifier;
    private static TooltipModifier rawRocketFuelNitroModifier;
    private static TooltipModifier solidRocketFuelModifier;
    private static TooltipModifier solidRocketFuelNitroModifier;
    private static TooltipModifier nitroRocketFuelModifier;

    @SubscribeEvent
    public static void onRegisterItemDecorations(RegisterItemDecorationsEvent event) {
        event.register(createtorpedotroubles.DEBUG_BAZOOKA.get(), DebugBazookaItemRenderer.DECORATOR);
    }

    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        if (event.getItemStack().getItem() instanceof small_he_rocket_item) {
            if (smallHeRocketModifier == null) {
                smallHeRocketModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.SMALL_HE_ROCKET.get(),
                        FontHelper.Palette.STANDARD_CREATE);
            }
            smallHeRocketModifier.modify(event);
        }
        if (event.getItemStack().getItem() instanceof small_shrapnel_rocket_item) {
            if (smallShrapnelRocketModifier == null) {
                smallShrapnelRocketModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.SMALL_SHRAPNEL_ROCKET.get(),
                        FontHelper.Palette.STANDARD_CREATE);
            }
            smallShrapnelRocketModifier.modify(event);
        }
        if (event.getItemStack().getItem() instanceof small_smoke_rocket_item) {
            if (smallSmokeRocketModifier == null) {
                smallSmokeRocketModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.SMALL_SMOKE_ROCKET.get(),
                        FontHelper.Palette.STANDARD_CREATE);
            }
            smallSmokeRocketModifier.modify(event);
        }
        if (event.getItemStack().getItem() instanceof small_liquid_rocket_item) {
            if (smallLiquidRocketModifier == null) {
                smallLiquidRocketModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.SMALL_LIQUID_ROCKET.get(), FontHelper.Palette.STANDARD_CREATE);
            }
            smallLiquidRocketModifier.modify(event);
        }
        if (event.getItemStack().getItem() instanceof small_aphe_rocket_item) {
            if (smallApheRocketModifier == null) {
                smallApheRocketModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.SMALL_APHE_ROCKET.get(), FontHelper.Palette.STANDARD_CREATE);
            }
            smallApheRocketModifier.modify(event);
        }
        if (event.getItemStack().getItem() instanceof small_nethersteel_rocket_item) {
            if (smallNethersteelRocketModifier == null) {
                smallNethersteelRocketModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.SMALL_NETHERSTEEL_ROCKET.get(), FontHelper.Palette.STANDARD_CREATE);
            }
            smallNethersteelRocketModifier.modify(event);
        }



        if (event.getItemStack().getItem() instanceof small_he_bomb_item) {
            if (smallHeBombModifier == null) {
                smallHeBombModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.SMALL_HE_BOMB.get(),
                        FontHelper.Palette.STANDARD_CREATE);
            }
            smallHeBombModifier.modify(event);
        }
        if (event.getItemStack().getItem() instanceof small_shrapnel_bomb_item) {
            if (smallShrapnelBombModifier == null) {
                smallShrapnelBombModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.SMALL_SHRAPNEL_BOMB.get(),
                        FontHelper.Palette.STANDARD_CREATE);
            }
            smallShrapnelBombModifier.modify(event);
        }
        if (event.getItemStack().getItem() instanceof small_smoke_bomb_item) {
            if (smallSmokeBombModifier == null) {
                smallSmokeBombModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.SMALL_SMOKE_BOMB.get(),
                        FontHelper.Palette.STANDARD_CREATE);
            }
            smallSmokeBombModifier.modify(event);
        }
        if (event.getItemStack().getItem() instanceof small_liquid_bomb_item) {
            if (smallLiquidBombModifier == null) {
                smallLiquidBombModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.SMALL_LIQUID_BOMB.get(), FontHelper.Palette.STANDARD_CREATE);
            }
            smallLiquidBombModifier.modify(event);
        }
        if (event.getItemStack().getItem() instanceof small_aphe_bomb_item) {
            if (smallApheBombModifier == null) {
                smallApheBombModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.SMALL_APHE_BOMB.get(), FontHelper.Palette.STANDARD_CREATE);
            }
            smallApheBombModifier.modify(event);
        }



        if (event.getItemStack().getItem() instanceof small_he_torpedo_item) {
            if (smallHeTorpedoModifier == null) {
                smallHeTorpedoModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.SMALL_HE_TORPEDO.get(), FontHelper.Palette.STANDARD_CREATE);
            }
            smallHeTorpedoModifier.modify(event);
        }



        if (event.getItemStack().is(createtorpedotroubles.SMALL_HE_WARHEAD.get())) {
            if (smallExplosiveWarheadModifier == null) {
                smallExplosiveWarheadModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.SMALL_HE_WARHEAD.get(),
                        FontHelper.Palette.STANDARD_CREATE);
            }
            smallExplosiveWarheadModifier.modify(event);
        }
        if (event.getItemStack().is(createtorpedotroubles.SMALL_SHRAPNEL_WARHEAD.get())) {
            if (smallShrapnelWarheadModifier == null) {
                smallShrapnelWarheadModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.SMALL_SHRAPNEL_WARHEAD.get(),
                        FontHelper.Palette.STANDARD_CREATE);
            }
            smallShrapnelWarheadModifier.modify(event);
        }
        if (event.getItemStack().is(createtorpedotroubles.SMALL_SMOKE_WARHEAD.get())) {
            if (smallSmokeWarheadModifier == null) {
                smallSmokeWarheadModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.SMALL_SMOKE_WARHEAD.get(),
                        FontHelper.Palette.STANDARD_CREATE);
            }
            smallSmokeWarheadModifier.modify(event);
        }
        if (event.getItemStack().is(createtorpedotroubles.SMALL_LIQUID_WARHEAD.get())) {
            if (smallLiquidWarheadModifier == null) {
                smallLiquidWarheadModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.SMALL_LIQUID_WARHEAD.get(), FontHelper.Palette.STANDARD_CREATE);
            }
            smallLiquidWarheadModifier.modify(event);
        }
        if (event.getItemStack().is(createtorpedotroubles.SMALL_APHE_WARHEAD.get())) {
            if (smallApheWarheadModifier == null) {
                smallApheWarheadModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.SMALL_APHE_WARHEAD.get(), FontHelper.Palette.STANDARD_CREATE);
            }
            smallApheWarheadModifier.modify(event);
        }



        if (event.getItemStack().getItem() instanceof debug_bazooka_item) {
            if (debugBazookaModifier == null) {
                debugBazookaModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.DEBUG_BAZOOKA.get(), FontHelper.Palette.STANDARD_CREATE);
            }
            debugBazookaModifier.modify(event);
        }



        if (event.getItemStack().getItem() == createtorpedotroubles.SMALL_MUNITIONS_HOLDER_ITEM.get()) {
            new ItemDescription.Modifier(
                    createtorpedotroubles.SMALL_MUNITIONS_HOLDER_ITEM.get(),
                    FontHelper.Palette.STANDARD_CREATE).modify(event);
        }
        if (event.getItemStack().is(createtorpedotroubles.SMALL_MUNITIONS_CONNECTOR.get())) {
            if (smallMunitionsConnectorModifier == null) {
                smallMunitionsConnectorModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.SMALL_MUNITIONS_CONNECTOR.get(),
                        FontHelper.Palette.STANDARD_CREATE);
            }
            smallMunitionsConnectorModifier.modify(event);
        }
        if (event.getItemStack().is(createtorpedotroubles.QUAD_ROCKET_LAUNCHER_BLOCK_ITEM.get())) {
            if (quadRocketLauncherModifier == null) {
                quadRocketLauncherModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.QUAD_ROCKET_LAUNCHER_BLOCK_ITEM.get(),
                        FontHelper.Palette.STANDARD_CREATE);
            }
            quadRocketLauncherModifier.modify(event);
        }
        if (event.getItemStack().is(createtorpedotroubles.AIR_INTAKE_ITEM.get())) {
            if (airIntakeItemModifier == null) {
                airIntakeItemModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.AIR_INTAKE_ITEM.get(),
                        FontHelper.Palette.STANDARD_CREATE);
            }
            airIntakeItemModifier.modify(event);
        }



        if (event.getItemStack().is(createtorpedotroubles.SMALL_SOLID_FUEL_TANK_NITRO.get())) {
            event.getToolTip().add(1, Component.literal("[NITRO]").withStyle(ChatFormatting.AQUA));
            if (smallSolidFuelTankNitroModifier == null) {
                smallSolidFuelTankNitroModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.SMALL_SOLID_FUEL_TANK_NITRO.get(),
                        FontHelper.Palette.STANDARD_CREATE);
            }
            smallSolidFuelTankNitroModifier.modify(event);
        }
        if (event.getItemStack().is(createtorpedotroubles.INCOMPLETE_SMALL_SOLID_FUEL_TANK_NITRO.get())) {
            event.getToolTip().add(1, Component.literal("[NITRO]").withStyle(ChatFormatting.AQUA));
            if (incompleteSmallSolidFuelTankNitroModifier == null) {
                incompleteSmallSolidFuelTankNitroModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.INCOMPLETE_SMALL_SOLID_FUEL_TANK_NITRO.get(),
                        FontHelper.Palette.STANDARD_CREATE);
            }
            incompleteSmallSolidFuelTankNitroModifier.modify(event);
        }
        if (event.getItemStack().is(createtorpedotroubles.BRASS_WIRE.get())) {
            if (brassWireModifier == null) {
                brassWireModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.BRASS_WIRE.get(),
                        FontHelper.Palette.STANDARD_CREATE);
            }
            brassWireModifier.modify(event);
        }
        if (event.getItemStack().is(createtorpedotroubles.RAW_ROCKET_FUEL.get())) {
            if (rawRocketFuelModifier == null) {
                rawRocketFuelModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.RAW_ROCKET_FUEL.get(),
                        FontHelper.Palette.STANDARD_CREATE);
            }
            rawRocketFuelModifier.modify(event);
        }
        if (event.getItemStack().is(createtorpedotroubles.RAW_ROCKET_FUEL_NITRO.get())) {
            event.getToolTip().add(1, Component.literal("[NITRO]").withStyle(ChatFormatting.AQUA));
            if (rawRocketFuelNitroModifier == null) {
                rawRocketFuelNitroModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.RAW_ROCKET_FUEL_NITRO.get(),
                        FontHelper.Palette.STANDARD_CREATE);
            }
            rawRocketFuelNitroModifier.modify(event);
        }
        if (event.getItemStack().is(createtorpedotroubles.SOLID_ROCKET_FUEL.get())) {
            if (solidRocketFuelModifier == null) {
                solidRocketFuelModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.SOLID_ROCKET_FUEL.get(),
                        FontHelper.Palette.STANDARD_CREATE);
            }
            solidRocketFuelModifier.modify(event);
        }
        if (event.getItemStack().is(createtorpedotroubles.SOLID_ROCKET_FUEL_NITRO.get())) {
            event.getToolTip().add(1, Component.literal("[NITRO]").withStyle(ChatFormatting.AQUA));
            if (solidRocketFuelNitroModifier == null) {
                solidRocketFuelNitroModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.SOLID_ROCKET_FUEL_NITRO.get(),
                        FontHelper.Palette.STANDARD_CREATE);
            }
            solidRocketFuelNitroModifier.modify(event);
        }
        if (event.getItemStack().is(createtorpedotroubles.NITRO_ROCKET_FUEL.get())) {
            if (nitroRocketFuelModifier == null) {
                nitroRocketFuelModifier = new ItemDescription.Modifier(
                        createtorpedotroubles.NITRO_ROCKET_FUEL.get(),
                        FontHelper.Palette.STANDARD_CREATE);
            }
            nitroRocketFuelModifier.modify(event);
        }
    }

    public static void playRocketEngineSound(small_rocket_projectile rocket) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        SoundEvent sound = BuiltInRegistries.SOUND_EVENT.get(
                createtorpedotroubles.resource("rocket_engine"));

        if (sound == null) return;

        mc.getSoundManager().play(
                new RocketEngineSoundInstance(sound, mc.player.level().random, mc.player, rocket, 128.0)
        );
    }
}