package com.kototop_cmb.createtorpedotroubles.index;

import com.kototop_cmb.createtorpedotroubles.block.functional.AirIntakeBlockEntity;
import com.kototop_cmb.createtorpedotroubles.block.munitions.small.holder.small_munitions_holder_block_entity;
import com.kototop_cmb.createtorpedotroubles.block.munitions.small.quad_rocket_launcher.quad_rocket_launcher_block_entity;
import com.kototop_cmb.createtorpedotroubles.createtorpedotroubles;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;

import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ctt_block_entity_types {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, createtorpedotroubles.MODID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<small_munitions_holder_block_entity>> SMALL_MUNITIONS_HOLDER =
            BLOCK_ENTITY_TYPES.register("small_munitions_holder",
                    () -> BlockEntityType.Builder.of(
                            small_munitions_holder_block_entity::new,
                            createtorpedotroubles.SMALL_MUNITIONS_HOLDER.get()
                    ).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AirIntakeBlockEntity>> AIR_INTAKE =
            BLOCK_ENTITY_TYPES.register("air_intake",
                    () -> BlockEntityType.Builder.of(
                            AirIntakeBlockEntity::new,
                            createtorpedotroubles.AIR_INTAKE.get()
                    ).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<quad_rocket_launcher_block_entity>> QUAD_ROCKET_LAUNCHER =
            BLOCK_ENTITY_TYPES.register("quad_rocket_launcher",
                    () -> BlockEntityType.Builder.of(
                            quad_rocket_launcher_block_entity::new,
                            createtorpedotroubles.QUAD_ROCKET_LAUNCHER_BLOCK.get()
                    ).build(null));

    public static void register() {}
}