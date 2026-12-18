package com.kototop_cmb.createtorpedotroubles.block.munitions.small.holder;

import com.kototop_cmb.createtorpedotroubles.Config;
import com.kototop_cmb.createtorpedotroubles.createtorpedotroubles;
import com.kototop_cmb.createtorpedotroubles.index.ctt_block_entity_types;
import com.kototop_cmb.createtorpedotroubles.index.ctt_data_components;
import com.kototop_cmb.createtorpedotroubles.index.ctt_entity_types;
import com.kototop_cmb.createtorpedotroubles.munition.small.bomb.small_liquid_bomb_projectile;
import com.kototop_cmb.createtorpedotroubles.munition.small.rocket.small_liquid_rocket_projectile;
import com.kototop_cmb.createtorpedotroubles.munition.small.rocket.small_rocket_projectile;
import com.kototop_cmb.createtorpedotroubles.munition.small.torpedo.small_torpedo_projectile;
import com.simibubi.create.AllItems;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import dev.ryanhcode.sable.api.block.BlockEntitySubLevelActor;
import dev.ryanhcode.sable.api.physics.handle.RigidBodyHandle;
import dev.ryanhcode.sable.companion.math.Pose3d;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import org.joml.Quaterniond;
import org.joml.Vector3d;
import rbasamoyai.createbigcannons.index.CBCDataComponents;
import rbasamoyai.createbigcannons.index.CBCItems;
import rbasamoyai.createbigcannons.munitions.AbstractCannonProjectile;
import rbasamoyai.createbigcannons.munitions.FuzedItemMunition;
import rbasamoyai.createbigcannons.munitions.big_cannon.FuzedBigCannonProjectile;
import rbasamoyai.createbigcannons.munitions.big_cannon.fluid_shell.EndFluidStack;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.FaceAttachedHorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;
import net.neoforged.neoforge.items.ItemStackHandler;

import javax.annotation.Nullable;
import java.util.List;

public class small_munitions_holder_block_entity extends SmartBlockEntity implements BlockEntitySubLevelActor {

    private static final TagKey<Item> SMALL_ROCKET_TAG =
            TagKey.create(Registries.ITEM, createtorpedotroubles.resource("small_rocket"));
    private static final TagKey<Item> SMALL_TORPEDO_TAG =
            TagKey.create(Registries.ITEM, createtorpedotroubles.resource("small_torpedo"));
    private static final TagKey<Item> SMALL_BOMB_TAG =
            TagKey.create(Registries.ITEM, createtorpedotroubles.resource("small_bomb"));

    public final ItemStackHandler inventory = new ItemStackHandler(16) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
            if (level != null) {
                level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
            }
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return isSmallRocket(stack) || isSmallBomb(stack) || isSmallTorpedo(stack) ||
                    stack.getItem() == createtorpedotroubles.SMALL_MUNITIONS_CONNECTOR.get();
        }
    };

    private int batch = 0;
    private boolean batchLocked = false;
    public boolean launchScheduled = false;
    private Vec3 contraptionVelocity = Vec3.ZERO;
    private Vec3 contraptionForward = new Vec3(0, 0, 1);
    private Vec3 contraptionUp = new Vec3(0, 1, 0);
    private Vec3 contraptionRight = new Vec3(1, 0, 0);
    private Vec3 contraptionLocalVelocity = Vec3.ZERO;
    private Vec3 contraptionVelocityComponent = Vec3.ZERO;
    private Vec3 spreadDirContraption = Vec3.ZERO;

    public small_munitions_holder_block_entity(BlockPos pos, BlockState state) {
        super(ctt_block_entity_types.SMALL_MUNITIONS_HOLDER.get(), pos, state);
    }

    @Override
    public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
    }

    private boolean isSmallRocket(ItemStack stack) {
        return stack.is(SMALL_ROCKET_TAG);
    }
    private boolean isSmallTorpedo(ItemStack stack) {
        return stack.is(SMALL_TORPEDO_TAG);
    }
    private boolean isSmallBomb(ItemStack stack) {
        return stack.is(SMALL_BOMB_TAG);
    }

    private int countConnectors() {
        int count = 0;
        for (int i = 0; i < 16; i++) {
            if (inventory.getStackInSlot(i).getItem() == createtorpedotroubles.SMALL_MUNITIONS_CONNECTOR.get()) count++;
        }
        return count;
    }

    private int countRockets() {
        int count = 0;
        for (int i = 0; i < 16; i++) {
            if (isSmallRocket(inventory.getStackInSlot(i)) || isSmallTorpedo(inventory.getStackInSlot(i))) count++;
        }
        return count;
    }

    private int countBombs() {
        int count = 0;
        for (int i = 0; i < 16; i++) {
            if (isSmallBomb(inventory.getStackInSlot(i))) count++;
        }
        return count;
    }

    @Nullable
    private EntityType<?> getProjectileType(ItemStack stack) {
        if (stack.getItem() == createtorpedotroubles.SMALL_HE_ROCKET.get()) {
            return ctt_entity_types.SMALL_HE_ROCKET_PROJECTILE.get();
        }
        if (stack.getItem() == createtorpedotroubles.SMALL_SHRAPNEL_ROCKET.get()) {
            return ctt_entity_types.SMALL_SHRAPNEL_ROCKET_PROJECTILE.get();
        }
        if (stack.getItem() == createtorpedotroubles.SMALL_HE_BOMB.get()) {
            return ctt_entity_types.SMALL_HE_BOMB_PROJECTILE.get();
        }
        if (stack.getItem() == createtorpedotroubles.SMALL_SHRAPNEL_BOMB.get()) {
            return ctt_entity_types.SMALL_SHRAPNEL_BOMB_PROJECTILE.get();
        }
        if (stack.getItem() == createtorpedotroubles.SMALL_SMOKE_BOMB.get()) {
            return ctt_entity_types.SMALL_SMOKE_BOMB_PROJECTILE.get();
        }
        if (stack.getItem() == createtorpedotroubles.SMALL_SMOKE_ROCKET.get()) {
            return ctt_entity_types.SMALL_SMOKE_ROCKET_PROJECTILE.get();
        }
        if (stack.getItem() == createtorpedotroubles.SMALL_LIQUID_BOMB.get()) {
            return ctt_entity_types.SMALL_LIQUID_BOMB_PROJECTILE.get();
        }
        if (stack.getItem() == createtorpedotroubles.SMALL_APHE_BOMB.get()) {
            return ctt_entity_types.SMALL_APHE_BOMB_PROJECTILE.get();
        }
        if (stack.getItem() == createtorpedotroubles.SMALL_LIQUID_ROCKET.get()) {
            return ctt_entity_types.SMALL_LIQUID_ROCKET_PROJECTILE.get();
        }
        if (stack.getItem() == createtorpedotroubles.SMALL_APHE_ROCKET.get()) {
            return ctt_entity_types.SMALL_APHE_ROCKET_PROJECTILE.get();
        }
        if (stack.getItem() == createtorpedotroubles.SMALL_NETHERSTEEL_ROCKET.get()) {
            return ctt_entity_types.SMALL_NETHERSTEEL_ROCKET_PROJECTILE.get();
        }
        if (stack.getItem() == createtorpedotroubles.SMALL_HE_TORPEDO.get()) {
            return ctt_entity_types.SMALL_HE_TORPEDO_PROJECTILE.get();
        }
        return null;
    }

    private int[] getAddCounts(boolean isConnector, boolean isRocket, boolean isBomb) {
        int c = countConnectors();
        int r = countRockets();
        int b = countBombs();

        int addConnector = 0;
        int addRocket = 0;
        int addBomb = 0;

        boolean hasRockets = r > 0;
        boolean hasBombs = b > 0;
        boolean isEmpty = r == 0 && b == 0;

        if (isRocket && hasBombs) return new int[]{0, 0, 0};
        if (isBomb && hasRockets) return new int[]{0, 0, 0};

        if (isConnector) {
            if (c == 0) {
                addConnector = 1;
            } else if (c == 1 && isEmpty) {
                addConnector = 1;
            } else if (hasRockets && c == r) {
                if (batch == 1 && c < 4) {
                    addConnector = 1;
                } else if (batch == 2 && c < 8) {
                    if (c % 2 == 0) {
                        addConnector = 2;
                    } else {
                        addConnector = 1;
                    }
                }
            } else if (hasBombs && c == b) {
                if (batch == 4 && c == 1 && b == 1) {
                    addConnector = 1;
                }
            }
            return new int[]{addConnector, 0, 0};
        }

        if (isRocket) {
            if (c == 0) return new int[]{0, 0, 0};

            if (batch == 0 || batch == 1) {
                if (c == 1 && r == 0)       { addRocket = 1; addConnector = 1; }
                else if (c == 2 && r == 1)  { addRocket = 1; }
                else if (c == 3 && r == 2)  { addRocket = 1; }
                else if (c == 4 && r == 3)  { addRocket = 1; }
            } else if (batch == 2) {
                if (c == 2 && r == 0)       { addRocket = 2; }
                else if (c == 3 && r == 2)  { addRocket = 1; }
                else if (c == 4 && r == 2)  { addRocket = 2; }
                else if (c == 4 && r == 3)  { addRocket = 1; }
                else if (c == 5 && r == 4)  { addRocket = 1; }
                else if (c == 6 && r == 4)  { addRocket = 2; }
                else if (c == 6 && r == 5)  { addRocket = 1; }
                else if (c == 7 && r == 6)  { addRocket = 1; }
                else if (c == 8 && r == 6)  { addRocket = 2; }
                else if (c == 8 && r == 7)  { addRocket = 1; }
            }
            return new int[]{addConnector, addRocket, 0};
        }

        if (isBomb) {
            if (c == 0) return new int[]{0, 0, 0};

            if (batch == 3 && b >= 1) return new int[]{0, 0, 0};

            if (c == 1 && b == 0) {
                addBomb = 1;
            } else if (c == 2 && b == 0) {
                addBomb = 2;
            } else if (c == 2 && b == 1) {
                addBomb = 1;
            }
            return new int[]{0, 0, addBomb};
        }

        return new int[]{0, 0, 0};
    }

    public ItemInteractionResult onUseItemOn(ItemStack heldItem, Player player, InteractionHand hand) {
        boolean isConnector = heldItem.getItem() == createtorpedotroubles.SMALL_MUNITIONS_CONNECTOR.get();
        boolean isRocket = isSmallRocket(heldItem);
        boolean isBomb = isSmallBomb(heldItem);
        if (!isConnector && !isRocket && !isBomb) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;

        int r = countRockets();
        int b = countBombs();

        if (isRocket && b > 0) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        if (isBomb && r > 0) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;

        int[] add = getAddCounts(isConnector, isRocket, isBomb);
        int addConnector = add[0];
        int addRocket = add[1];
        int addBomb = add[2];

        int toAdd;
        if (isConnector) toAdd = addConnector;
        else if (isRocket) toAdd = addRocket;
        else toAdd = addBomb;

        if (toAdd == 0) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        if (heldItem.getCount() < toAdd) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;

        int inserted = 0;
        for (int i = 0; i < toAdd; i++) {
            int slot = findNextEmptySlot();
            if (slot == -1) break;
            ItemStack copy = heldItem.copy();
            copy.setCount(1);
            inventory.setStackInSlot(slot, copy);
            inserted++;
        }

        if (inserted > 0) {
            if (!player.isCreative()) heldItem.shrink(inserted);

            int newC = countConnectors();
            int newR = countRockets();
            int newB = countBombs();

            if (isConnector) {
                if (newC == 2 && newR == 0 && newB == 0) {
                    batch = 2;
                }
            } else if (isRocket) {
                if (newC >= 2 && (batch == 0 || batch == 2)) {
                    batch = 2;
                } else if (batch == 0) {
                    batch = 1;
                }
                batchLocked = true;
            } else if (isBomb) {
                if (newC >= 2) {
                    batch = 4;
                } else {
                    batch = 3;
                }
                batchLocked = true;
            }

            if (newC == 0 && newR == 0 && newB == 0) {
                batch = 0;
                batchLocked = false;
            }

            return ItemInteractionResult.SUCCESS;
        }

        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    private int findNextEmptySlot() {
        for (int i = 0; i < 16; i++) {
            if (inventory.getStackInSlot(i).isEmpty()) return i;
        }
        return -1;
    }

    public InteractionResult onUseWithoutItem(Player player, InteractionHand hand) {
        if (!player.isShiftKeyDown()) return InteractionResult.PASS;

        for (int i = 15; i >= 0; i--) {
            ItemStack stack = inventory.getStackInSlot(i);
            if (!stack.isEmpty()) {
                ItemStack extracted = inventory.extractItem(i, 1, false);
                if (!extracted.isEmpty()) {
                    player.getInventory().placeItemBackInInventory(extracted);
                    if (isInventoryEmpty()) {
                        batch = 0;
                        batchLocked = false;
                    }
                    return InteractionResult.SUCCESS;
                }
            }
        }
        return InteractionResult.PASS;
    }

    private boolean isInventoryEmpty() {
        for (int i = 0; i < 16; i++) {
            if (!inventory.getStackInSlot(i).isEmpty()) return false;
        }
        return true;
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

    public int getRocketCount() {
        return countRockets();
    }
    public int getConnectorCount() {
        return countConnectors();
    }

    public void launchMunition() {
        int c = countConnectors();
        int r = countRockets();
        int b = countBombs();

        boolean canFire = (c == r && r > 0) || (c == b && b > 0);
        if (!canFire) return;

        int connectorSlot = -1;
        int munitionSlot = -1;
        boolean isBomb = b > 0;

        for (int i = 15; i >= 0; i--) {
            ItemStack stack = inventory.getStackInSlot(i);
            if (!stack.isEmpty()) {
                if (munitionSlot == -1 && (isSmallRocket(stack) || isSmallBomb(stack))) {
                    munitionSlot = i;
                } else if (connectorSlot == -1 && stack.getItem() == createtorpedotroubles.SMALL_MUNITIONS_CONNECTOR.get()) {
                    connectorSlot = i;
                }
                if (munitionSlot != -1 && connectorSlot != -1) break;
            }
        }

        if (munitionSlot == -1 || connectorSlot == -1) return;

        ItemStack munitionStack = inventory.getStackInSlot(munitionSlot);
        Level level = this.getLevel();
        if (level == null || level.isClientSide) return;

        EntityType<?> projectileType = getProjectileType(munitionStack);
        if (projectileType == null) return;
        AbstractCannonProjectile projectile = (AbstractCannonProjectile) projectileType.create(level);

        Direction facing = getBlockState().getValue(FaceAttachedHorizontalDirectionalBlock.FACING);
        Vec3 launchDir = Vec3.atLowerCornerOf(facing.getNormal());

        double spread = Math.toRadians(Config.server().smallHolderSpread.get());
        double yaw = Math.atan2(launchDir.x, launchDir.z);
        double pitch = Math.asin(launchDir.y);
        yaw += (level.random.nextDouble() - 0.5) * spread * 2;
        pitch += (level.random.nextDouble() - 0.5) * spread * 2;
        Vec3 spreadDir = new Vec3(
                Math.cos(pitch) * Math.sin(yaw),
                Math.sin(pitch),
                Math.cos(pitch) * Math.cos(yaw)
        ).normalize();

//        if (Config.server().smallHolderContraptionSpread.get()) {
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

        Vec3 pos = Vec3.atCenterOf(this.getBlockPos()).add(this.contraptionLocalVelocity.scale(0.05));
        projectile.setPos(pos.x, pos.y, pos.z);

//        Vec3 contraptionComponent = contraptionVelocityComponent;

//        Vec3 projectileVelocity; useless probably because sable updated and now automatically sets velocity for all spawned entities
//        if (isBomb) {
//            projectileVelocity = contraptionComponent;
//        } else {
//            Vec3 baseVelocity = spreadDir.scale(Config.server().smallHolderVelocity.get()/20);
//            projectileVelocity = contraptionComponent.add(baseVelocity);
//        }

        boolean isTorpedo = isSmallTorpedo(munitionStack);

        Vec3 projectileVelocity;
        if (isBomb) {
            projectileVelocity = Vec3.ZERO;
        } else if (isTorpedo) {
            projectileVelocity = spreadDir.scale(2.5/20);
        } else {
            projectileVelocity = spreadDir.scale(Config.server().smallHolderVelocity.get()/20);
        }

        projectile.setDeltaMovement(projectileVelocity);
        projectile.setOrientation(spreadDir);

        if (munitionStack.getItem() instanceof FuzedItemMunition) {
            ItemContainerContents items = munitionStack.getOrDefault(CBCDataComponents.FUZE, ItemContainerContents.EMPTY);
            if (projectile instanceof FuzedBigCannonProjectile fuzed) {
                fuzed.setFuze(items.copyOne());
            }
        }

        if (!isBomb && !isTorpedo && munitionStack.has(ctt_data_components.NITRO_FUEL.get()) &&
                munitionStack.getOrDefault(ctt_data_components.NITRO_FUEL.get(), false)) {
            if (projectile instanceof small_rocket_projectile rocketProjectile) {
                rocketProjectile.setNitroFuel(true);
            }
        }

        if (isTorpedo && projectile instanceof small_torpedo_projectile torpedoProjectile
                && munitionStack.has(ctt_data_components.TORPEDO_DEPTH.get())) {
            torpedoProjectile.setTargetDepth(munitionStack.get(ctt_data_components.TORPEDO_DEPTH.get()));
        }

        if (projectile instanceof small_liquid_rocket_projectile liquid) {
            CustomData data = munitionStack.getOrDefault(CBCDataComponents.FLUID_CONTENT, CustomData.EMPTY);
            if (!data.isEmpty()) {
                FluidTank tank = new FluidTank(1000);
                tank.readFromNBT(level.registryAccess(), data.copyTag());
                FluidStack fstack = tank.getFluid();
                if (!fstack.isEmpty()) {
                    liquid.setFluidStack(new EndFluidStack(fstack.getFluid(), fstack.getAmount(), fstack.getComponentsPatch()));
                }
            }
        }

        if (projectile instanceof small_liquid_bomb_projectile liquid) {
            CustomData data = munitionStack.getOrDefault(CBCDataComponents.FLUID_CONTENT, CustomData.EMPTY);
            if (!data.isEmpty()) {
                FluidTank tank = new FluidTank(1000);
                tank.readFromNBT(level.registryAccess(), data.copyTag());
                FluidStack fstack = tank.getFluid();
                if (!fstack.isEmpty()) {
                    liquid.setFluidStack(new EndFluidStack(fstack.getFluid(), fstack.getAmount(), fstack.getComponentsPatch()));
                }
            }
        }

        level.addFreshEntity(projectile);
        inventory.extractItem(munitionSlot, 1, false);
        inventory.extractItem(connectorSlot, 1, false);

        if (isInventoryEmpty()) {
            batch = 0;
            batchLocked = false;
        }

        if (!isBomb || !isTorpedo) {
            Vec3 backDir = launchDir.normalize().reverse();
            Vec3 start = Vec3.atCenterOf(this.getBlockPos()).add(backDir.scale(1));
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
    }

    public List<ItemStack> getAllStacks() {
        List<ItemStack> stacks = new java.util.ArrayList<>();
        for (int i = 0; i < 16; i++) {
            ItemStack stack = inventory.getStackInSlot(i);
            if (!stack.isEmpty()) stacks.add(stack);
        }
        return stacks;
    }

    public int getBatch() {
        return batch;
    }

    @Override
    protected void write(CompoundTag tag, HolderLookup.Provider registries, boolean clientPacket) {
        super.write(tag, registries, clientPacket);
        tag.put("Inventory", inventory.serializeNBT(registries));
        tag.putInt("Batch", batch);
        tag.putBoolean("BatchLocked", batchLocked);
        tag.putBoolean("LaunchScheduled", launchScheduled);
    }

    @Override
    protected void read(CompoundTag tag, HolderLookup.Provider registries, boolean clientPacket) {
        super.read(tag, registries, clientPacket);
        inventory.deserializeNBT(registries, tag.getCompound("Inventory"));
        batch = tag.getInt("Batch");
        batchLocked = tag.getBoolean("BatchLocked");
        launchScheduled = tag.getBoolean("LaunchScheduled");
    }
}