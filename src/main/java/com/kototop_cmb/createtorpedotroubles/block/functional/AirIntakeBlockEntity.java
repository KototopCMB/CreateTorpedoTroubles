package com.kototop_cmb.createtorpedotroubles.block.functional;

import com.kototop_cmb.createtorpedotroubles.index.ctt_block_entity_types;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

public class AirIntakeBlockEntity extends SmartBlockEntity {

    public AirIntakeBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public AirIntakeBlockEntity(BlockPos pos, BlockState state) {
        super(ctt_block_entity_types.AIR_INTAKE.get(), pos, state);
    }

    @Override
    public void addBehaviours(List<BlockEntityBehaviour> behaviours) {}
}