package com.kototop_cmb.createtorpedotroubles.block.munitions.small.quad_rocket_launcher;

import com.kototop_cmb.createtorpedotroubles.createtorpedotroubles;
import com.mojang.serialization.MapCodec;

import com.simibubi.create.content.equipment.wrench.IWrenchable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;

import javax.annotation.Nullable;

public class quad_rocket_launcher_extension_block extends HorizontalDirectionalBlock implements IWrenchable {

    public static final MapCodec<quad_rocket_launcher_extension_block> CODEC = simpleCodec(p -> new quad_rocket_launcher_extension_block());
    public static final EnumProperty<Offset> OFFSET = EnumProperty.create("offset", Offset.class);

    public enum Offset implements StringRepresentable {
        FRONT("front"),
        BACK("back");

        private final String name;

        Offset(String name) {
            this.name = name;
        }

        @Override
        public String getSerializedName() {
            return name;
        }
    }

    public quad_rocket_launcher_extension_block() {
        super(BlockBehaviour.Properties.of()
                .mapColor(MapColor.METAL)
                .strength(2.0f, 3.0f)
                .requiresCorrectToolForDrops()
                .noOcclusion());
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(FACING, Direction.NORTH)
                .setValue(OFFSET, Offset.BACK));
    }

    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, OFFSET);
    }

    @Nullable
    private BlockPos findBase(LevelAccessor level, BlockPos pos, BlockState state) {
        Direction facing = state.getValue(FACING);
        Offset offset = state.getValue(OFFSET);
        Direction extensionDir = facing;

        Direction toCenter = offset == Offset.FRONT ? extensionDir.getOpposite() : extensionDir;

        BlockPos basePos = pos.relative(toCenter);
        BlockState baseState = level.getBlockState(basePos);
        if (baseState.getBlock() instanceof quad_rocket_launcher_block
                && baseState.getValue(quad_rocket_launcher_block.FACING) == facing) {
            return basePos;
        }
        return null;
    }

    @Override
    public ItemStack getCloneItemStack(BlockState state, HitResult target, LevelReader level, BlockPos pos, Player player) {
        return new ItemStack(createtorpedotroubles.QUAD_ROCKET_LAUNCHER_BLOCK_ITEM.get());
    }

    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        if (!state.is(newState.getBlock()) && !isMoving) {
            BlockPos basePos = findBase(level, pos, state);
            if (basePos != null) {
                level.destroyBlock(basePos, true);
            }
        }
        super.onRemove(state, level, pos, newState, isMoving);
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        BlockPos basePos = findBase(level, pos, state);
        if (basePos != null) {
            level.destroyBlockProgress(basePos.hashCode(), basePos, -1);
            if (!level.isClientSide() && player.isCreative()) {
                level.destroyBlock(basePos, false);
            }
        }
        return super.playerWillDestroy(level, pos, state, player);
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState,
                                  LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        BlockPos basePos = findBase(level, pos, state);
        if (basePos == null) {
            return Blocks.AIR.defaultBlockState();
        }
        return state;
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
                                              Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (state.getValue(OFFSET) != Offset.BACK) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;

        Direction facing = state.getValue(FACING);
        Direction extensionDir = facing;
        Direction backSide = extensionDir.getOpposite();

        if (hitResult.getDirection() != backSide) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;

        BlockPos basePos = findBase(level, pos, state);
        if (basePos != null && level.getBlockEntity(basePos) instanceof quad_rocket_launcher_block_entity be) {
            return be.onUseItemOn(player.getItemInHand(hand), player, hand);
        }
        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos,
                                               Player player, BlockHitResult hitResult) {
        if (state.getValue(OFFSET) != Offset.BACK) return InteractionResult.PASS;

        BlockPos basePos = findBase(level, pos, state);
        if (basePos != null && level.getBlockEntity(basePos) instanceof quad_rocket_launcher_block_entity be) {
            be.extractRockets(player);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    @Override
    public InteractionResult onWrenched(BlockState state, UseOnContext context) {
        return InteractionResult.PASS;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext ctx) {
        return Block.box(0, 0, 0, 16, 16, 16);
    }
}