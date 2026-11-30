package com.kototop_cmb.createtorpedotroubles.block.munitions.small.holder;

import com.kototop_cmb.createtorpedotroubles.index.ctt_block_entity_types;
import com.mojang.serialization.MapCodec;
import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.foundation.block.IBE;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FaceAttachedHorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class small_munitions_holder_block extends FaceAttachedHorizontalDirectionalBlock
        implements IWrenchable, IBE<small_munitions_holder_block_entity> {

    public static final MapCodec<small_munitions_holder_block> CODEC =
            simpleCodec(p -> new small_munitions_holder_block());

    private static final VoxelShape SHAPE_FLOOR_NORTH = Block.box(4, 0, 0, 12, 2, 16);
    private static final VoxelShape SHAPE_FLOOR_SOUTH = Block.box(4, 0, 0, 12, 2, 16);
    private static final VoxelShape SHAPE_FLOOR_EAST = Block.box(0, 0, 4, 16, 2, 12);
    private static final VoxelShape SHAPE_FLOOR_WEST = Block.box(0, 0, 4, 16, 2, 12);

    private static final VoxelShape SHAPE_CEILING_NORTH = Block.box(4, 14, 0, 12, 16, 16);
    private static final VoxelShape SHAPE_CEILING_SOUTH = Block.box(4, 14, 0, 12, 16, 16);
    private static final VoxelShape SHAPE_CEILING_EAST = Block.box(0, 14, 4, 16, 16, 12);
    private static final VoxelShape SHAPE_CEILING_WEST = Block.box(0, 14, 4, 16, 16, 12);

    public small_munitions_holder_block() {
        super(BlockBehaviour.Properties.of()
                .mapColor(MapColor.PODZOL)
                .strength(2.0f, 3.0f)
                .requiresCorrectToolForDrops()
                .noOcclusion());
    }

    @Override
    protected MapCodec<? extends FaceAttachedHorizontalDirectionalBlock> codec() {
        return CODEC;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Direction clickedFace = context.getClickedFace();
        if (clickedFace == Direction.UP) {
            return this.defaultBlockState()
                    .setValue(FACE, AttachFace.FLOOR)
                    .setValue(FACING, context.getHorizontalDirection().getOpposite());
        }
        if (clickedFace == Direction.DOWN) {
            return this.defaultBlockState()
                    .setValue(FACE, AttachFace.CEILING)
                    .setValue(FACING, context.getHorizontalDirection().getOpposite());
        }
        return null;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACE, FACING);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext ctx) {
        AttachFace face = state.getValue(FACE);
        Direction facing = state.getValue(FACING);

        return switch (face) {
            case CEILING -> switch (facing) {
                case NORTH -> SHAPE_CEILING_NORTH;
                case SOUTH -> SHAPE_CEILING_SOUTH;
                case EAST -> SHAPE_CEILING_EAST;
                case WEST -> SHAPE_CEILING_WEST;
                default -> SHAPE_CEILING_NORTH;
            };
            case FLOOR -> switch (facing) {
                case NORTH -> SHAPE_FLOOR_NORTH;
                case SOUTH -> SHAPE_FLOOR_SOUTH;
                case EAST -> SHAPE_FLOOR_EAST;
                case WEST -> SHAPE_FLOOR_WEST;
                default -> SHAPE_FLOOR_NORTH;
            };
            case WALL -> SHAPE_FLOOR_NORTH;
        };
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (state.getValue(FACE) == AttachFace.WALL) {
            return state.setValue(FACE, AttachFace.FLOOR);
        }
        return super.updateShape(state, direction, neighborState, level, pos, neighborPos);
    }

    @Override
    public BlockState getRotatedBlockState(BlockState state, Direction targetedFace) {
        Direction currentFacing = state.getValue(FACING);
        if (targetedFace.getAxis() == Direction.Axis.Y) {
            return state.setValue(FACING, currentFacing.getClockWise());
        }
        if (targetedFace.getAxis() == currentFacing.getAxis()) {
            return state;
        }
        return state;
    }

    @Override
    public Class<small_munitions_holder_block_entity> getBlockEntityClass() {
        return small_munitions_holder_block_entity.class;
    }

    @Override
    public BlockEntityType<? extends small_munitions_holder_block_entity> getBlockEntityType() {
        return ctt_block_entity_types.SMALL_MUNITIONS_HOLDER.get();
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
                                              Player player, InteractionHand hand, BlockHitResult hitResult) {
        return onBlockEntityUseItemOn(level, pos,
                be -> be.onUseItemOn(player.getItemInHand(hand), player, hand));
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos,
                                               Player player, BlockHitResult hitResult) {
        return onBlockEntityUse(level, pos,
                be -> be.onUseWithoutItem(player, InteractionHand.MAIN_HAND));
    }

    @Override
    public void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, BlockPos fromPos, boolean isMoving) {
        if (level.isClientSide) return;

        boolean hasSignal = level.hasNeighborSignal(pos);

        withBlockEntityDo(level, pos, be -> {
            if (hasSignal) {
                if (!be.launchScheduled) {
                    be.launchScheduled = true;
                    be.launchMunition();
                }
            } else {
                be.launchScheduled = false;
            }
        });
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
        }
        super.onRemove(state, level, pos, newState, isMoving);
    }
}