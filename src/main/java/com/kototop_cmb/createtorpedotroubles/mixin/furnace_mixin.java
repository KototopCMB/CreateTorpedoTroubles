package com.kototop_cmb.createtorpedotroubles.mixin;

import com.kototop_cmb.createtorpedotroubles.createtorpedotroubles;

import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.core.BlockPos;
import net.minecraft.server.ServerAdvancementManager;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.phys.AABB;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractFurnaceBlockEntity.class)
public class furnace_mixin {

    @Shadow
    int litTime;

    @Unique
    private boolean hadSolidFuel = false;

    @Inject(
            method = "getBurnDuration",
            at = @At("RETURN"),
            cancellable = true
    )
    private void modifyBurnDuration(ItemStack fuel, CallbackInfoReturnable<Integer> cir) {
        if (fuel.getItem() == createtorpedotroubles.SOLID_ROCKET_FUEL.get()) {
            this.hadSolidFuel = true;
            cir.setReturnValue(4);
        }
    }

    @Inject(
            method = "serverTick(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/entity/AbstractFurnaceBlockEntity;)V",
            at = @At("HEAD")
    )
    private static void onTick(
            Level level,
            BlockPos pos,
            net.minecraft.world.level.block.state.BlockState state,
            AbstractFurnaceBlockEntity blockEntity,
            CallbackInfo ci
    ) {
        furnace_mixin self = (furnace_mixin) (Object) blockEntity;

        if (self.hadSolidFuel && self.litTime == 2) {
            if (!level.isClientSide) {
                level.explode(
                        null,
                        pos.getX() + 0.5,
                        pos.getY() + 0.5,
                        pos.getZ() + 0.5,
                        3.0F,
                        true,
                        Level.ExplosionInteraction.TNT
                );

                AABB area = new AABB(pos).inflate(8);
                for (ServerPlayer player : level.getEntitiesOfClass(ServerPlayer.class, area)) {
                    ServerAdvancementManager advancements = player.server.getAdvancements();
                    AdvancementHolder advancement = advancements.get(createtorpedotroubles.resource("furnace_explosion"));
                    if (advancement != null) {
                        player.getAdvancements().award(advancement, "impossible");
                    }
                }
            }
        }
    }
}