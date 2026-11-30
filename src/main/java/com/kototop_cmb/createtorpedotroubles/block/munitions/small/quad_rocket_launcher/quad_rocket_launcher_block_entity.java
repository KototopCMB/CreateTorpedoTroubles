package com.kototop_cmb.createtorpedotroubles.block.munitions.small.quad_rocket_launcher;

import com.kototop_cmb.createtorpedotroubles.Config;
import com.kototop_cmb.createtorpedotroubles.createtorpedotroubles;
import com.kototop_cmb.createtorpedotroubles.index.ctt_block_entity_types;
import com.kototop_cmb.createtorpedotroubles.index.ctt_data_components;
import com.kototop_cmb.createtorpedotroubles.index.ctt_entity_types;
import com.kototop_cmb.createtorpedotroubles.munition.small.rocket.small_liquid_rocket_projectile;
import com.kototop_cmb.createtorpedotroubles.munition.small.rocket.small_rocket_projectile;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.AllItems;

import dev.ryanhcode.sable.api.block.BlockEntitySubLevelActor;
import dev.ryanhcode.sable.api.physics.handle.RigidBodyHandle;
import dev.ryanhcode.sable.companion.math.Pose3d;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.joml.Quaterniond;
import org.joml.Vector3d;
import rbasamoyai.createbigcannons.index.CBCDataComponents;
import rbasamoyai.createbigcannons.munitions.AbstractCannonProjectile;
import rbasamoyai.createbigcannons.munitions.FuzedItemMunition;
import rbasamoyai.createbigcannons.munitions.big_cannon.FuzedBigCannonProjectile;
import rbasamoyai.createbigcannons.munitions.big_cannon.fluid_shell.EndFluidStack;
import rbasamoyai.createbigcannons.index.CBCItems;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

public class quad_rocket_launcher_block_entity extends SmartBlockEntity implements BlockEntitySubLevelActor {

    private static final TagKey<Item> SMALL_ROCKET_TAG =
            TagKey.create(Registries.ITEM, createtorpedotroubles.resource("small_rocket"));
    private static final TagKey<Item> SMALL_TORPEDO_TAG =
            TagKey.create(Registries.ITEM, createtorpedotroubles.resource("small_torpedo"));

    public final ItemStackHandler inventory = new ItemStackHandler(4) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
            if (level != null) {
                level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
            }
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return isSmallRocketNoTorpedo(stack);
        }
    };

    public boolean launchScheduled = false;
    private Vec3 contraptionVelocity = Vec3.ZERO;
    private Vec3 contraptionForward = new Vec3(0, 0, 1);
    private Vec3 contraptionUp = new Vec3(0, 1, 0);
    private Vec3 contraptionRight = new Vec3(1, 0, 0);
    private Vec3 contraptionLocalVelocity = Vec3.ZERO;
    private Vec3 contraptionVelocityComponent = Vec3.ZERO;
    private Vec3 spreadDirContraption = Vec3.ZERO;

    public quad_rocket_launcher_block_entity(BlockPos pos, BlockState state) {
        super(ctt_block_entity_types.QUAD_ROCKET_LAUNCHER.get(), pos, state);
    }

    @Override
    public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
    }

    private boolean isSmallRocketNoTorpedo(ItemStack stack) {
        return stack.is(SMALL_ROCKET_TAG) && !stack.is(SMALL_TORPEDO_TAG);
    }

    public List<ItemStack> getAllStacks() {
        List<ItemStack> stacks = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            ItemStack stack = inventory.getStackInSlot(i);
            if (!stack.isEmpty()) stacks.add(stack);
        }
        return stacks;
    }

    private int findNextEmptySlot() {
        for (int i = 0; i < 4; i++) {
            if (inventory.getStackInSlot(i).isEmpty()) return i;
        }
        return -1;
    }

    public ItemInteractionResult onUseItemOn(ItemStack heldItem, Player player, InteractionHand hand) {
        if (!isSmallRocketNoTorpedo(heldItem)) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;

        int slot = findNextEmptySlot();
        if (slot == -1) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;

        if (!player.isCreative()) heldItem.shrink(1);
        ItemStack copy = heldItem.copy();
        copy.setCount(1);
        inventory.setStackInSlot(slot, copy);

        return ItemInteractionResult.SUCCESS;
    }

    public void extractRockets(Player player) {
        if (player == null || !player.isShiftKeyDown()) return;
        for (int i = 3; i >= 0; i--) {
            ItemStack stack = inventory.getStackInSlot(i);
            if (!stack.isEmpty()) {
                ItemStack extracted = inventory.extractItem(i, 1, false);
                if (!extracted.isEmpty()) {
                    player.getInventory().placeItemBackInInventory(extracted);
                    return;
                }
            }
        }
    }

    @Nullable
    private EntityType<?> getProjectileType(ItemStack stack) {
        if (stack.getItem() == createtorpedotroubles.SMALL_HE_ROCKET.get())
            return ctt_entity_types.SMALL_HE_ROCKET_PROJECTILE.get();
        if (stack.getItem() == createtorpedotroubles.SMALL_SHRAPNEL_ROCKET.get())
            return ctt_entity_types.SMALL_SHRAPNEL_ROCKET_PROJECTILE.get();
        if (stack.getItem() == createtorpedotroubles.SMALL_SMOKE_ROCKET.get())
            return ctt_entity_types.SMALL_SMOKE_ROCKET_PROJECTILE.get();
        if (stack.getItem() == createtorpedotroubles.SMALL_LIQUID_ROCKET.get())
            return ctt_entity_types.SMALL_LIQUID_ROCKET_PROJECTILE.get();
        if (stack.getItem() == createtorpedotroubles.SMALL_APHE_ROCKET.get())
            return ctt_entity_types.SMALL_APHE_ROCKET_PROJECTILE.get();
        if (stack.getItem() == createtorpedotroubles.SMALL_NETHERSTEEL_ROCKET.get())
            return ctt_entity_types.SMALL_NETHERSTEEL_ROCKET_PROJECTILE.get();
        return null;
    }

    @Override
    public void sable$physicsTick(ServerSubLevel subLevel, RigidBodyHandle handle, double timeStep) {
        Vector3d linearVel = handle.getLinearVelocity(new Vector3d());
        this.contraptionVelocity = new Vec3(linearVel.x, linearVel.y, linearVel.z);

        Pose3d pose = subLevel.logicalPose();
        Quaterniond orientation = pose.orientation();

        Vector3d forward = new Vector3d(0, 0, 1).rotate(orientation);
        Vector3d up = new Vector3d(0, 1, 0).rotate(orientation);
        Vector3d right = new Vector3d(1, 0, 0).rotate(orientation);

        this.contraptionForward = new Vec3(forward.x, forward.y, forward.z);
        this.contraptionUp = new Vec3(up.x, up.y, up.z);
        this.contraptionRight = new Vec3(right.x, right.y, right.z);

        double localX = this.contraptionVelocity.dot(this.contraptionRight);
        double localY = this.contraptionVelocity.dot(this.contraptionUp);
        double localZ = this.contraptionVelocity.dot(this.contraptionForward);
        this.contraptionLocalVelocity = new Vec3(localX, localY, localZ);
    }

    private int launchCooldown = 0;

    @Override
    public void tick() {
        super.tick();
        if (launchCooldown > 0) {
            launchCooldown--;
        }

        if (level != null && !level.isClientSide) {
            boolean hasSignal = level.hasNeighborSignal(worldPosition);
            if (hasSignal && launchCooldown <= 0) {
                launch();
            }
        }
    }

    public void launch() {
        Level level = this.getLevel();
        if (level == null || level.isClientSide) return;

        if (launchCooldown > 0) return;
        launchCooldown = Config.server().quadRocketLauncherCooldown.get();

        int slot = -1;
        for (int i = 3; i >= 0; i--) {
            if (!inventory.getStackInSlot(i).isEmpty()) {
                slot = i;
                break;
            }
        }
        if (slot == -1) return;

        ItemStack stack = inventory.getStackInSlot(slot);
        EntityType<?> projectileType = getProjectileType(stack);
        if (projectileType == null) return;

        Direction facing = getBlockState().getValue(quad_rocket_launcher_block.FACING);
        Vec3 launchDir = Vec3.atLowerCornerOf(facing.getNormal());

        AbstractCannonProjectile projectile = (AbstractCannonProjectile) projectileType.create(level);

        double spread = Math.toRadians(Config.server().quadRocketLauncherSpread.get());
        double yaw = Math.atan2(launchDir.x, launchDir.z);
        double offsetYaw = yaw + (level.random.nextDouble() - 0.5) * spread * 2;
        double offsetPitch = (level.random.nextDouble() - 0.5) * spread * 2;
        Vec3 spreadDir = new Vec3(
                Math.cos(offsetPitch) * Math.sin(offsetYaw),
                Math.sin(offsetPitch),
                Math.cos(offsetPitch) * Math.cos(offsetYaw)
        ).normalize();

//        if (Config.server().quadRocketLauncherContraptionSpread.get()) {
//            if (contraptionVelocity.length() != 0) {
//                double yawContraption = Math.atan2(this.contraptionLocalVelocity.x, this.contraptionLocalVelocity.z);
//                double pitchContraption = Math.asin(this.contraptionLocalVelocity.y / this.contraptionLocalVelocity.length());
//
//                yawContraption += (level.random.nextDouble() - 0.5) * spread * 2;
//                pitchContraption += (level.random.nextDouble() - 0.5) * spread * 2;
//
//                Vec3 spreadDirContraption = new Vec3(
//                        Math.cos(pitchContraption) * Math.sin(yawContraption),
//                        Math.sin(pitchContraption),
//                        Math.cos(pitchContraption) * Math.cos(yawContraption)
//                ).normalize().scale(contraptionVelocity.length());
//
//                contraptionVelocityComponent = spreadDirContraption.scale(0.05);
//            } else {
//                contraptionVelocityComponent = Vec3.ZERO;
//            }
//        } else {
//            contraptionVelocityComponent = this.contraptionLocalVelocity.scale(0.05);
//        }

//        Vec3 contraptionComponent = this.contraptionVelocityComponent;

        Vec3 pos = Vec3.atCenterOf(this.getBlockPos()).add(launchDir.scale(2.0)).add(this.contraptionLocalVelocity.scale(0.05));
        projectile.setPos(pos.x, pos.y, pos.z);
        projectile.setDeltaMovement(spreadDir.scale(Config.server().quadRocketLauncherVelocity.get()/20));
//        projectile.setDeltaMovement(contraptionComponent.add(spreadDir.scale(Config.server().quadRocketLauncherVelocity.get()/20)));
        projectile.setOrientation(spreadDir);

        if (stack.getItem() instanceof FuzedItemMunition) {
            ItemContainerContents items = stack.getOrDefault(CBCDataComponents.FUZE, ItemContainerContents.EMPTY);
            if (projectile instanceof FuzedBigCannonProjectile fuzed) {
                fuzed.setFuze(items.copyOne());
            }
        }

        if (stack.has(ctt_data_components.NITRO_FUEL.get()) &&
                stack.getOrDefault(ctt_data_components.NITRO_FUEL.get(), false)) {
            if (projectile instanceof small_rocket_projectile rocketProjectile) {
                rocketProjectile.setNitroFuel(true);
            }
        }

        if (projectile instanceof small_liquid_rocket_projectile liquid) {
            CustomData data = stack.getOrDefault(CBCDataComponents.FLUID_CONTENT, CustomData.EMPTY);
            if (!data.isEmpty()) {
                FluidTank tank = new FluidTank(1000);
                tank.readFromNBT(level.registryAccess(), data.copyTag());
                FluidStack fstack = tank.getFluid();
                if (!fstack.isEmpty()) {
                    liquid.setFluidStack(new EndFluidStack(fstack.getFluid(), fstack.getAmount(), fstack.getComponentsPatch()));
                }
            }
        }

        level.playSound(null, pos.x, pos.y, pos.z,
                net.minecraft.sounds.SoundEvents.GENERIC_EXPLODE,
                net.minecraft.sounds.SoundSource.BLOCKS, 1.0F, 2.0F);

        level.addFreshEntity(projectile);
        inventory.extractItem(slot, 1, false);

        Vec3 backDir = launchDir.normalize().reverse();
        Vec3 start = Vec3.atCenterOf(this.getBlockPos()).add(backDir.scale(2));
        Vec3 end = start.add(backDir.scale(1));

        AABB area = new AABB(start, end).inflate(0.75);
        for (LivingEntity entity : this.level.getEntitiesOfClass(LivingEntity.class, area)) {
            if (entity instanceof Player player) {
                for (InteractionHand hand : InteractionHand.values()) {
                    ItemStack held = player.getItemInHand(hand);
                    if (held.is(Items.POTATO)) {
                        int count = held.getCount();
                        player.setItemInHand(hand, new ItemStack(Items.BAKED_POTATO, count));
                        if (player instanceof ServerPlayer serverPlayer) {
                            var adv = serverPlayer.server.getAdvancements().get(
                                    createtorpedotroubles.resource("potato_rocket"));
                            if (adv != null) {
                                serverPlayer.getAdvancements().award(adv, "impossible");
                            }
                        }
                    }
                }
            }
            ItemStack headStack = entity.getItemBySlot(EquipmentSlot.HEAD);
            if (headStack.is(CBCItems.GAS_MASK.get()) || headStack.is(AllItems.COPPER_DIVING_HELMET.get()) || headStack.is(AllItems.NETHERITE_DIVING_HELMET.get()) || (entity instanceof Player p && p.isCreative())) continue;
            if (!Config.server().exhaustDamage.get()) continue;
            entity.hurt(entity.damageSources().onFire(), 2.5f);
            entity.setRemainingFireTicks(100);
            entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60, 0, false, false, true));
        }
    }

    @Override
    protected void write(CompoundTag tag, HolderLookup.Provider registries, boolean clientPacket) {
        super.write(tag, registries, clientPacket);
        tag.put("Inventory", inventory.serializeNBT(registries));
        tag.putBoolean("LaunchScheduled", launchScheduled);
    }

    @Override
    protected void read(CompoundTag tag, HolderLookup.Provider registries, boolean clientPacket) {
        super.read(tag, registries, clientPacket);
        inventory.deserializeNBT(registries, tag.getCompound("Inventory"));
        launchScheduled = tag.getBoolean("LaunchScheduled");
    }
}