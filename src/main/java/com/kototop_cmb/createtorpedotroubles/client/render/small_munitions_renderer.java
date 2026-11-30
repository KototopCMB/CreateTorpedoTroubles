package com.kototop_cmb.createtorpedotroubles.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import rbasamoyai.createbigcannons.munitions.big_cannon.AbstractBigCannonProjectile;
import rbasamoyai.createbigcannons.utils.CBCUtils;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class small_munitions_renderer<T extends AbstractBigCannonProjectile> extends EntityRenderer<T> {

    public small_munitions_renderer(EntityRendererProvider.Context context) {
        super(context);
        this.shadowRadius = 0.5F;
    }

    @Override
    public void render(T entity, float entityYaw, float partialTicks, PoseStack poseStack,
                       MultiBufferSource buffers, int packedLight) {
        BlockState blockState = entity.getRenderedBlockState();
        if (blockState.getRenderShape() == RenderShape.MODEL) {
            Vec3 vel = entity.getOrientation();
            if (vel.lengthSqr() < 1.0E-4) {
                vel = new Vec3(0.0F, -1.0F, 0.0F);
            }

            poseStack.pushPose();
            if (vel.horizontalDistanceSqr() > 1.0E-4 && Math.abs(vel.y) > 0.01) {
                Vec3 horizontal = (new Vec3(vel.x, 0.0F, vel.z)).normalize();
                poseStack.mulPose(CBCUtils.mat4x4fFacing(vel.normalize().reverse(), horizontal));
                poseStack.mulPose(CBCUtils.mat4x4fFacing(horizontal));
            } else {
                poseStack.mulPose(CBCUtils.mat4x4fFacing(vel.normalize()));
            }

            poseStack.translate(-0.5F, -0.5F, -0.5F);
            Minecraft.getInstance().getBlockRenderer().renderSingleBlock(
                    blockState, poseStack, buffers, packedLight, OverlayTexture.NO_OVERLAY);
            poseStack.popPose();
        }

        super.render(entity, entityYaw, partialTicks, poseStack, buffers, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(T entity) {
        return null;
    }
}