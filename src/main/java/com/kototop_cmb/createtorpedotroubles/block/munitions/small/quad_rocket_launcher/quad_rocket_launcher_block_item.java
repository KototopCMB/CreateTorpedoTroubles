package com.kototop_cmb.createtorpedotroubles.block.munitions.small.quad_rocket_launcher;

import net.createmod.catnip.data.Pair;
import net.createmod.catnip.outliner.Outliner;
import net.createmod.catnip.platform.CatnipServices;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.AABB;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

public class quad_rocket_launcher_block_item extends BlockItem {

    public quad_rocket_launcher_block_item(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public InteractionResult place(BlockPlaceContext ctx) {
        Level level = ctx.getLevel();
        BlockPos centerPos = ctx.getClickedPos();
        quad_rocket_launcher_block launcherBlock = (quad_rocket_launcher_block) this.getBlock();
        Direction extensionDir = quad_rocket_launcher_block.getExtensionDirForPlacement(ctx);

        if (!launcherBlock.canPlaceAt(level, centerPos, extensionDir)) {
            if (level.isClientSide()) {
                CatnipServices.PLATFORM.executeOnClientOnly(() -> () -> showBounds(ctx, extensionDir));
            }
            return InteractionResult.FAIL;
        }

        InteractionResult result = super.place(ctx);
        if (result == InteractionResult.FAIL && level.isClientSide()) {
            CatnipServices.PLATFORM.executeOnClientOnly(() -> () -> showBounds(ctx, extensionDir));
        }
        return result;
    }

    @OnlyIn(Dist.CLIENT)
    public void showBounds(BlockPlaceContext context, Direction extensionDir) {
        BlockPos pos = context.getClickedPos();
        BlockPos pos1 = pos.relative(extensionDir);
        BlockPos pos2 = pos.relative(extensionDir.getOpposite());
        Player player = context.getPlayer();
        if (player instanceof LocalPlayer localPlayer) {
            Outliner.getInstance().showAABB(Pair.of("quad_launcher", pos),
                            new AABB(pos1).minmax(new AABB(pos2)))
                    .colored(0xFF5555);
            localPlayer.displayClientMessage(
                    Component.translatable("block.createtorpedotroubles.quad_rocket_launcher.not_enough_space"),
                    true);
        }
    }
}