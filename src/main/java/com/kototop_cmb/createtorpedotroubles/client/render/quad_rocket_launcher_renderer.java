package com.kototop_cmb.createtorpedotroubles.client.render;

import com.kototop_cmb.createtorpedotroubles.block.munitions.small.quad_rocket_launcher.quad_rocket_launcher_block;
import com.kototop_cmb.createtorpedotroubles.block.munitions.small.quad_rocket_launcher.quad_rocket_launcher_block_entity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.simibubi.create.foundation.blockEntity.renderer.SafeBlockEntityRenderer;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

public class quad_rocket_launcher_renderer extends SafeBlockEntityRenderer<quad_rocket_launcher_block_entity> {

    public quad_rocket_launcher_renderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    protected void renderSafe(quad_rocket_launcher_block_entity be, float partialTicks, PoseStack ms,
                              MultiBufferSource buffer, int light, int overlay) {
        List<ItemStack> stacks = be.getAllStacks();
        if (stacks.isEmpty()) return;

        BlockState state = be.getBlockState();
        Direction facing = state.getValue(quad_rocket_launcher_block.FACING);

        float yRot = facing.toYRot() + 90;
        if (facing == Direction.NORTH || facing == Direction.SOUTH) {
            yRot = facing.toYRot() + 270;
        }
        ItemRenderer itemRenderer = Minecraft.getInstance().getItemRenderer();

        for (int i = 0; i < stacks.size(); i++) {
            ItemStack stack = stacks.get(i);
            if (stack.isEmpty()) continue;

            ms.pushPose();
            ms.translate(0.5, 0.5, 0.5);
            ms.mulPose(com.mojang.math.Axis.YP.rotationDegrees(yRot));
            if (i == 0) {
                ms.translate(0, (double) 4/16, (double) -4/16);
            } else if (i == 1) {
                ms.translate(0, (double) 4/16, (double) 4/16);
            } else if (i == 2) {
                ms.translate(0, (double) -4/16, (double) 4/16);
            } else if (i == 3) {
                ms.translate(0, (double) -4/16, (double) -4/16);
            }
            ms.scale(2.0f, 2.0f, 2.0f);

            itemRenderer.renderStatic(stack, ItemDisplayContext.FIXED, light, overlay, ms, buffer, be.getLevel(), 0);
            ms.popPose();
        }
    }
}