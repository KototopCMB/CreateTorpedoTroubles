package com.kototop_cmb.createtorpedotroubles.block.munitions.small.quad_rocket_launcher;

import com.kototop_cmb.createtorpedotroubles.createtorpedotroubles;
import com.kototop_cmb.createtorpedotroubles.index.ctt_block_entity_types;
import com.mojang.serialization.MapCodec;
import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.foundation.block.IBE;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.item.ItemStack;

public class quad_rocket_launcher_block extends HorizontalDirectionalBlock
        implements IWrenchable, IBE<quad_rocket_launcher_block_entity> {

    public static final MapCodec<quad_rocket_launcher_block> CODEC = simpleCodec(p -> new quad_rocket_launcher_block());

    public quad_rocket_launcher_block() {
        super(BlockBehaviour.Properties.of()
                .mapColor(MapColor.METAL)
                .strength(2.0f, 3.0f)
                .requiresCorrectToolForDrops()
                .noOcclusion());
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(FACING, Direction.NORTH));
    }

    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    public static Direction getExtensionDir(BlockState state) {
        return state.getValue(FACING);
    }

    public static Direction getExtensionDirForPlacement(BlockPlaceContext context) {
        return context.getHorizontalDirection().getOpposite();
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    public boolean canPlaceAt(Level level, BlockPos centerPos, Direction extensionDir) {
        BlockPos pos1 = centerPos.relative(extensionDir);
        BlockPos pos2 = centerPos.relative(extensionDir.getOpposite());
        return level.getBlockState(pos1).canBeReplaced() && level.getBlockState(pos2).canBeReplaced();
    }

    @Override
    public void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean isMoving) {
        super.onPlace(state, level, pos, oldState, isMoving);
        if (!level.getBlockTicks().hasScheduledTick(pos, this)) {
            level.scheduleTick(pos, this, 1);
        }
    }

    @Override
    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        Direction facing = state.getValue(FACING);
        Direction extensionDir = getExtensionDir(state);

        BlockPos posFront = pos.relative(extensionDir);
        BlockPos posBack = pos.relative(extensionDir.getOpposite());

        BlockState extensionState = createtorpedotroubles.QUAD_ROCKET_LAUNCHER_EXTENSION_BLOCK.get()
                .defaultBlockState()
                .setValue(quad_rocket_launcher_extension_block.FACING, facing);

        if (!level.getBlockState(posFront).is(createtorpedotroubles.QUAD_ROCKET_LAUNCHER_EXTENSION_BLOCK.get())) {
            if (!level.getBlockState(posFront).canBeReplaced()) {
                level.destroyBlock(pos, true);
                return;
            }
            level.setBlockAndUpdate(posFront, extensionState.setValue(quad_rocket_launcher_extension_block.OFFSET,
                    quad_rocket_launcher_extension_block.Offset.FRONT));
        }

        if (!level.getBlockState(posBack).is(createtorpedotroubles.QUAD_ROCKET_LAUNCHER_EXTENSION_BLOCK.get())) {
            if (!level.getBlockState(posBack).canBeReplaced()) {
                level.destroyBlock(pos, true);
                return;
            }
            level.setBlockAndUpdate(posBack, extensionState.setValue(quad_rocket_launcher_extension_block.OFFSET,
                    quad_rocket_launcher_extension_block.Offset.BACK));
        }
    }

    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        if (!state.is(newState.getBlock()) && !isMoving) {
            withBlockEntityDo(level, pos, be -> {
                for (int i = 0; i < be.inventory.getSlots(); i++) {
                    ItemStack stack = be.inventory.getStackInSlot(i);
                    if (!stack.isEmpty()) {
                        popResource(level, pos, stack);
                        be.inventory.setStackInSlot(i, ItemStack.EMPTY);
                    }
                }
            });

            Direction extensionDir = getExtensionDir(state);
            Direction facing = state.getValue(FACING);
            BlockPos posFront = pos.relative(extensionDir);
            BlockPos posBack = pos.relative(extensionDir.getOpposite());

            BlockState frontState = level.getBlockState(posFront);
            BlockState backState = level.getBlockState(posBack);

            if (frontState.getBlock() instanceof quad_rocket_launcher_extension_block
                    && frontState.getValue(quad_rocket_launcher_extension_block.FACING) == facing
                    && frontState.getValue(quad_rocket_launcher_extension_block.OFFSET) == quad_rocket_launcher_extension_block.Offset.FRONT) {
                level.destroyBlock(posFront, false);
            }
            if (backState.getBlock() instanceof quad_rocket_launcher_extension_block
                    && backState.getValue(quad_rocket_launcher_extension_block.FACING) == facing
                    && backState.getValue(quad_rocket_launcher_extension_block.OFFSET) == quad_rocket_launcher_extension_block.Offset.BACK) {
                level.destroyBlock(posBack, false);
            }
        }
        super.onRemove(state, level, pos, newState, isMoving);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext ctx) {
        return Block.box(0, 0, 0, 16, 16, 16);
    }

    @Override
    public BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    public BlockState mirror(BlockState state, Mirror mirror) {
        return state.setValue(FACING, mirror.mirror(state.getValue(FACING)));
    }

    @Override
    public BlockState getRotatedBlockState(BlockState state, Direction targetedFace) {
        if (targetedFace.getAxis().isHorizontal()) {
            return state.setValue(FACING, state.getValue(FACING).getClockWise(targetedFace.getAxis()));
        }
        return state;
    }

    @Override
    public InteractionResult onWrenched(BlockState state, UseOnContext context) {
        return InteractionResult.PASS;
    }

    @Override
    public Class<quad_rocket_launcher_block_entity> getBlockEntityClass() {
        return quad_rocket_launcher_block_entity.class;
    }

    @Override
    public BlockEntityType<? extends quad_rocket_launcher_block_entity> getBlockEntityType() {
        return ctt_block_entity_types.QUAD_ROCKET_LAUNCHER.get();
    }
}