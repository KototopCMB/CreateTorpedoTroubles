package com.kototop_cmb.createtorpedotroubles.index;

import com.kototop_cmb.createtorpedotroubles.createtorpedotroubles;
import com.mojang.serialization.Codec;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;

import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ctt_data_components {

    public static final DeferredRegister<DataComponentType<?>> DATA_COMPONENTS =
            DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, createtorpedotroubles.MODID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Boolean>> NITRO_FUEL =
            DATA_COMPONENTS.register("nitro_fuel", () -> DataComponentType.<Boolean>builder()
                    .persistent(Codec.BOOL)
                    .networkSynchronized(ByteBufCodecs.BOOL)
                    .build());

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> TORPEDO_DEPTH =
            DATA_COMPONENTS.register("torpedo_depth", () -> DataComponentType.<Integer>builder()
                    .persistent(Codec.INT)
                    .networkSynchronized(ByteBufCodecs.VAR_INT)
                    .build());

    public static void register() {}
}