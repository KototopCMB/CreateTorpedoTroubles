package com.kototop_cmb.createtorpedotroubles.index;

import com.kototop_cmb.createtorpedotroubles.createtorpedotroubles;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;

public class ctt_damage_types {

    public static final ResourceKey<DamageType> SMALL_ROCKET = register("small_rocket");
    public static final ResourceKey<DamageType> SMALL_BOMB = register("small_bomb");
    public static final ResourceKey<DamageType> SMALL_TORPEDO = register("small_torpedo");

    public static void init() {}

    private static ResourceKey<DamageType> register(String id) {
        return ResourceKey.create(Registries.DAMAGE_TYPE, createtorpedotroubles.resource(id));
    }
}