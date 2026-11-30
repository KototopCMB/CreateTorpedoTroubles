package com.kototop_cmb.createtorpedotroubles.client.render;

import com.kototop_cmb.createtorpedotroubles.block.munitions.small.holder.small_munitions_holder_block_entity;
import com.kototop_cmb.createtorpedotroubles.createtorpedotroubles;
import com.mojang.blaze3d.vertex.PoseStack;
import com.simibubi.create.foundation.blockEntity.renderer.SafeBlockEntityRenderer;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.FaceAttachedHorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.AttachFace;

import java.util.List;

public class small_munitions_holder_renderer extends SafeBlockEntityRenderer<small_munitions_holder_block_entity> {

    private static final TagKey<net.minecraft.world.item.Item> SMALL_ROCKET_TAG =
            TagKey.create(Registries.ITEM, createtorpedotroubles.resource("small_rocket"));

    private static final TagKey<net.minecraft.world.item.Item> SMALL_BOMB_TAG =
            TagKey.create(Registries.ITEM, createtorpedotroubles.resource("small_bomb"));

    public small_munitions_holder_renderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    protected void renderSafe(small_munitions_holder_block_entity be, float partialTicks, PoseStack ms,
                              MultiBufferSource buffer, int light, int overlay) {
        List<ItemStack> stacks = be.getAllStacks();
        if (stacks.isEmpty()) return;

        BlockState state = be.getBlockState();
        AttachFace face = state.getValue(FaceAttachedHorizontalDirectionalBlock.FACE);
        Direction facing = state.getValue(FaceAttachedHorizontalDirectionalBlock.FACING);

        float yRot = facing.toYRot() + 90;

        if (face == AttachFace.FLOOR) {
            if (facing == Direction.NORTH || facing == Direction.SOUTH) {
                yRot = facing.toYRot() + 270;
            }
        }

        int batch = be.getBatch();

        ms.pushPose();
        ms.translate(0.5, 0.5, 0.5);
        if (face == AttachFace.CEILING) {
            ms.mulPose(com.mojang.math.Axis.XP.rotationDegrees(180));
        }
        ms.mulPose(com.mojang.math.Axis.YP.rotationDegrees(yRot));

        ItemRenderer itemRenderer = Minecraft.getInstance().getItemRenderer();

        int connector_count = 0;
        int rocket_count = 0;

        for (int i = 0; i < stacks.size(); i++) {
            ItemStack stack = stacks.get(i);
            if (stack.isEmpty()) continue;

            boolean isConnector = stack.getItem() == createtorpedotroubles.SMALL_MUNITIONS_CONNECTOR.get();
            boolean isRocket = stack.is(SMALL_ROCKET_TAG);
            boolean isBomb = stack.is(SMALL_BOMB_TAG);

            int rocketCount = be.getRocketCount();
            int connectorCount = be.getConnectorCount();

            ms.pushPose();

            if (batch == 0) {
                ms.translate(0, -6.5/16 + 0.125/16, 0);
                ms.scale(0.5f, 0.5f, 0.5f);
                ms.mulPose(com.mojang.math.Axis.XP.rotationDegrees(90));
            }

            if (batch == 1) {
                if (isConnector) {
                    ms.translate((double) 1/16 * i, -6.5/16 + 0.125/16 + i * 3.5/16, 0);
                    ms.scale(0.5f, 0.5f, 0.5f);
                    ms.mulPose(com.mojang.math.Axis.XP.rotationDegrees(90));
                } else if (isRocket) {
                    ms.translate((double) (i-1) * 1/16, (double) -2/16 + (i-1) * 3.5/16, 0);
                    ms.scale(2.0f, 2.0f, 2.0f);
                }
            } else if (batch == 2) {
                if(isConnector) {
                    connector_count+=1;
                    int current_layer = connector_count/2;
                    int i_layer = connector_count%2;
                    double ils = (i_layer==1?0:(double)1/16);
                    ms.translate((double) 2/16 * current_layer - ils*2, -6.5/16 + 0.125/16 + (double) (current_layer * 7)/16 - ils*7, (i_layer==1?-1:1)*(double)4/16);
                    ms.scale(0.5f, 0.5f, 0.5f);
                    ms.mulPose(com.mojang.math.Axis.XP.rotationDegrees(90));
                }
                else {
                    rocket_count+=1;
                    int current_layer = rocket_count/2;
                    int i_layer = rocket_count%2;
                    double ils = (i_layer==1?0:(double)1/16);
                    ms.translate((double) current_layer * 2/16 - ils*2, (double) -2/16 + (double) (current_layer * 7)/16 - ils*7, (i_layer==1?-1:1)*(double)4/16);
                    ms.scale(2.0f, 2.0f, 2.0f);
                }
            } else if (batch == 3) {
                if (isConnector) {
                    ms.translate(0, -6.5/16 + 0.125/16, 0);
                    ms.scale(0.5f, 0.5f, 0.5f);
                    ms.mulPose(com.mojang.math.Axis.XP.rotationDegrees(90));
                } else if (isBomb) {
                    ms.translate((double) 2/16, (double) -1/16, 0);
                    ms.scale(2.0f, 2.0f, 2.0f);
                }
            } else if (batch == 4) {
                if (i % 2 == 0) {
                    if (isConnector) {
                        ms.translate(0, -6.5/16 + 0.125/16, (double) -4/16);
                        ms.scale(0.5f, 0.5f, 0.5f);
                        ms.mulPose(com.mojang.math.Axis.XP.rotationDegrees(90));
                    } else if (isBomb) {
                        ms.translate((double) 2/16, (double) -1/16, (double) -4/16);
                        ms.scale(2.0f, 2.0f, 2.0f);
                    }
                } else {
                    if (isConnector) {
                        ms.translate(0, -6.5/16 + 0.125/16, (double) 4/16);
                        ms.scale(0.5f, 0.5f, 0.5f);
                        ms.mulPose(com.mojang.math.Axis.XP.rotationDegrees(90));
                    } else if (isBomb) {
                        if (i == 3) {
                            ms.translate((double) 2 / 16, (double) -1 / 16, (double) 4/16);
                            ms.scale(2.0f, 2.0f, 2.0f);
                        } else {
                            ms.translate((double) 2 / 16, (double) -1 / 16, (double) -4/16);
                            ms.scale(2.0f, 2.0f, 2.0f);
                        }
                    }
                }
            }

            itemRenderer.renderStatic(stack, ItemDisplayContext.FIXED, light, overlay, ms, buffer, be.getLevel(), 0);
            ms.popPose();
        }

        ms.popPose();
    }
}