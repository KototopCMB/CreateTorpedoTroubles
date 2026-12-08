package com.kototop_cmb.createtorpedotroubles.item.interactive;

import com.kototop_cmb.createtorpedotroubles.Config;
import com.kototop_cmb.createtorpedotroubles.client.render.DebugBazookaItemRenderer;
import com.kototop_cmb.createtorpedotroubles.createtorpedotroubles;
import com.kototop_cmb.createtorpedotroubles.index.ctt_data_components;
import com.kototop_cmb.createtorpedotroubles.index.ctt_entity_types;
import com.kototop_cmb.createtorpedotroubles.munition.small.bomb.small_bomb_projectile;
import com.kototop_cmb.createtorpedotroubles.munition.small.bomb.small_liquid_bomb_projectile;
import com.kototop_cmb.createtorpedotroubles.munition.small.rocket.small_liquid_rocket_projectile;
import com.kototop_cmb.createtorpedotroubles.munition.small.rocket.small_rocket_projectile;
import com.kototop_cmb.createtorpedotroubles.munition.small.torpedo.small_torpedo_projectile;
import com.simibubi.create.AllItems;
import com.simibubi.create.foundation.item.CustomArmPoseItem;
import com.simibubi.create.foundation.item.render.SimpleCustomRenderer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import rbasamoyai.createbigcannons.index.CBCDataComponents;
import rbasamoyai.createbigcannons.index.CBCItems;
import rbasamoyai.createbigcannons.munitions.FuzedItemMunition;
import rbasamoyai.createbigcannons.munitions.big_cannon.fluid_shell.EndFluidStack;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

//import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;

import javax.annotation.Nullable;
import java.util.function.Consumer;
//import java.util.function.Consumer;

public class debug_bazooka_item extends Item implements CustomArmPoseItem {

    public static final TagKey<Item> SMALL_ROCKET_TAG =
            TagKey.create(Registries.ITEM, createtorpedotroubles.resource("small_rocket"));
    public static final TagKey<Item> SMALL_TORPEDO_TAG =
            TagKey.create(Registries.ITEM, createtorpedotroubles.resource("small_torpedo"));
    public static final TagKey<Item> SMALL_BOMB_TAG =
            TagKey.create(Registries.ITEM, createtorpedotroubles.resource("small_bomb"));

    @Nullable
    public static ItemStack findAmmo(Player player) {
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            ItemStack stack = player.getInventory().getItem(i);
            if (stack.is(SMALL_ROCKET_TAG) || stack.is(SMALL_TORPEDO_TAG) || stack.is(SMALL_BOMB_TAG)) {
                return stack;
            }
        }
        return null;
    }

    @Override
    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        return slotChanged || newStack.getItem() != oldStack.getItem();
    }

    //@SuppressWarnings("removal")
    //@Override
    //public void initializeClient(Consumer<IClientItemExtensions> consumer) {
    //    consumer.accept(SimpleCustomRenderer.create(this, new DebugBazookaItemRenderer()));
    //}

    @SuppressWarnings("removal")
    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(com.kototop_cmb.createtorpedotroubles.client.CTTClientItemExtensions.createDebugBazooka());
    }

    public debug_bazooka_item(Properties properties) {
        super(properties);
    }

    @Nullable
    private EntityType<?> getProjectileType(ItemStack stack) {
        if (stack.getItem() == createtorpedotroubles.SMALL_HE_ROCKET.get()) {
            return ctt_entity_types.SMALL_HE_ROCKET_PROJECTILE.get();
        }
        if (stack.getItem() == createtorpedotroubles.SMALL_SHRAPNEL_ROCKET.get()) {
            return ctt_entity_types.SMALL_SHRAPNEL_ROCKET_PROJECTILE.get();
        }
        if (stack.getItem() == createtorpedotroubles.SMALL_SMOKE_ROCKET.get()) {
            return ctt_entity_types.SMALL_SMOKE_ROCKET_PROJECTILE.get();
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
        if (stack.getItem() == createtorpedotroubles.SMALL_HE_BOMB.get()) {
            return ctt_entity_types.SMALL_HE_BOMB_PROJECTILE.get();
        }
        if (stack.getItem() == createtorpedotroubles.SMALL_SHRAPNEL_BOMB.get()) {
            return ctt_entity_types.SMALL_SHRAPNEL_BOMB_PROJECTILE.get();
        }
        if (stack.getItem() == createtorpedotroubles.SMALL_SMOKE_BOMB.get()) {
            return ctt_entity_types.SMALL_SMOKE_BOMB_PROJECTILE.get();
        }
        if (stack.getItem() == createtorpedotroubles.SMALL_LIQUID_BOMB.get()) {
            return ctt_entity_types.SMALL_LIQUID_BOMB_PROJECTILE.get();
        }
        if (stack.getItem() == createtorpedotroubles.SMALL_APHE_BOMB.get()) {
            return ctt_entity_types.SMALL_APHE_BOMB_PROJECTILE.get();
        }
        return null;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide) {
            ItemStack launcher = player.getItemInHand(hand);

            double spread = Math.toRadians(Config.server().bazookaSpread.get());
            double rocketV = Config.server().bazookaRocketSpeed.get()/20;
            double torpedoV = Config.server().bazookaTorpedoSpeed.get()/20;
            double bombV = Config.server().bazookaBombSpeed.get()/20;
            double knockbackForce = Config.server().bazookaKnockback.get();
            int cooldown = Config.server().bazookaCooldown.get();
            int bombCooldown = Config.server().bazookaBombCooldown.get();

            for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
                ItemStack stack = player.getInventory().getItem(i);
                if (stack.is(SMALL_ROCKET_TAG) && !stack.is(SMALL_TORPEDO_TAG)) {
                    EntityType<?> projectileType = getProjectileType(stack);
                    if (projectileType == null) continue;
                    small_rocket_projectile projectile = (small_rocket_projectile) projectileType.create(level);

                    if (stack.has(ctt_data_components.NITRO_FUEL.get()) &&
                            stack.getOrDefault(ctt_data_components.NITRO_FUEL.get(), false)) {
                        projectile.setNitroFuel(true);
                    }

                    Vec3 playerVel = player.getDeltaMovement();
                    Vec3 look = player.getLookAngle();
                    Vec3 futurePos = player.getEyePosition().add(playerVel).add(look.scale(0.75));
                    projectile.setPos(futurePos.x, futurePos.y, futurePos.z);

                    double yaw = Math.atan2(look.x, look.z);
                    double pitch = Math.asin(look.y);
                    yaw += (level.random.nextDouble() - 0.5) * spread * 2;
                    pitch += (level.random.nextDouble() - 0.5) * spread * 2;
                    Vec3 spreadDir = new Vec3(
                            Math.cos(pitch) * Math.sin(yaw),
                            Math.sin(pitch),
                            Math.cos(pitch) * Math.cos(yaw)
                    ).normalize();

                    Vec3 velocity = spreadDir.scale(rocketV).add(playerVel);

                    projectile.setDeltaMovement(velocity);
                    projectile.setOrientation(look);

                    if (stack.getItem() instanceof FuzedItemMunition) {
                        ItemContainerContents items = stack.getOrDefault(CBCDataComponents.FUZE, ItemContainerContents.EMPTY);
                        projectile.setFuze(items.copyOne());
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

                    player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                            net.minecraft.sounds.SoundEvents.GENERIC_EXPLODE,
                            net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 2.0F);

                    level.addFreshEntity(projectile);
                    projectile.addUntouchableEntity(player, 2);

                    Vec3 knockback = look.scale(-knockbackForce);
                    player.push(knockback.x, knockback.y + knockbackForce*2/3, knockback.z);
                    player.hurtMarked = true;

                    if (!player.isCreative()) {
                        stack.shrink(1);
                    }

                    player.getCooldowns().addCooldown(this, cooldown);

                    Vec3 backDir = look.normalize().reverse();
                    Vec3 start = player.getEyePosition().add(backDir.scale(1));
                    Vec3 end = start.add(backDir.scale(1));

                    AABB area = new AABB(start, end).inflate(0.75);
                    for (LivingEntity entity : level.getEntitiesOfClass(LivingEntity.class, area)) {
                        if (entity instanceof Player) {
                            for (InteractionHand hand1 : InteractionHand.values()) {
                                ItemStack held = player.getItemInHand(hand1);
                                if (held.is(Items.POTATO)) {
                                    int count = held.getCount();
                                    player.setItemInHand(hand1, new ItemStack(Items.BAKED_POTATO, count));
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

                    return InteractionResultHolder.fail(launcher);
                } else if (stack.is(SMALL_TORPEDO_TAG) && stack.is(SMALL_ROCKET_TAG)) {
                    EntityType<?> projectileType = getProjectileType(stack);
                    if (projectileType == null) continue;
                    small_torpedo_projectile projectile = (small_torpedo_projectile) projectileType.create(level);

                    if (stack.has(ctt_data_components.TORPEDO_DEPTH.get())) {
                        projectile.setTargetDepth(stack.get(ctt_data_components.TORPEDO_DEPTH.get()));
                    }

                    Vec3 playerVel = player.getDeltaMovement();
                    Vec3 look = player.getLookAngle();
                    Vec3 futurePos = player.getEyePosition().add(playerVel).add(look.scale(0.75));
                    projectile.setPos(futurePos.x, futurePos.y - 0.5, futurePos.z);

                    double yaw = Math.atan2(look.x, look.z);
                    double pitch = Math.asin(look.y);
                    yaw += (level.random.nextDouble() - 0.5) * spread * 2;
                    pitch += (level.random.nextDouble() - 0.5) * spread * 2;
                    Vec3 spreadDir = new Vec3(
                            Math.cos(pitch) * Math.sin(yaw),
                            Math.sin(pitch),
                            Math.cos(pitch) * Math.cos(yaw)
                    ).normalize();

                    Vec3 velocity = spreadDir.scale(torpedoV).add(playerVel);

                    projectile.setDeltaMovement(velocity);
                    projectile.setOrientation(look);

                    if (stack.getItem() instanceof FuzedItemMunition) {
                        ItemContainerContents items = stack.getOrDefault(CBCDataComponents.FUZE, ItemContainerContents.EMPTY);
                        projectile.setFuze(items.copyOne());
                    }

                    player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                            net.minecraft.sounds.SoundEvents.GENERIC_EXPLODE,
                            net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 2.0F);

                    level.addFreshEntity(projectile);
                    projectile.addUntouchableEntity(player, 2);

                    Vec3 knockback = look.scale(-knockbackForce);
                    player.push(knockback.x, knockback.y + knockbackForce*2/3, knockback.z);
                    player.hurtMarked = true;;

                    if (!player.isCreative()) {
                        stack.shrink(1);
                    }

                    player.getCooldowns().addCooldown(this, cooldown);

                    return InteractionResultHolder.fail(launcher);
                } else if (stack.is(SMALL_BOMB_TAG)) {
                    EntityType<?> projectileType = getProjectileType(stack);
                    if (projectileType == null) continue;
                    small_bomb_projectile projectile = (small_bomb_projectile) projectileType.create(level);

                    Vec3 playerVel = player.getDeltaMovement();
                    Vec3 look = player.getLookAngle();
                    Vec3 futurePos = player.getEyePosition().add(playerVel).add(look.scale(0.75));
                    projectile.setPos(futurePos.x, futurePos.y - 0.5, futurePos.z);

                    double yaw = Math.atan2(look.x, look.z);
                    double pitch = Math.asin(look.y);
                    yaw += (level.random.nextDouble() - 0.5) * spread * 2;
                    pitch += (level.random.nextDouble() - 0.5) * spread * 2;
                    Vec3 spreadDir = new Vec3(
                            Math.cos(pitch) * Math.sin(yaw),
                            Math.sin(pitch),
                            Math.cos(pitch) * Math.cos(yaw)
                    ).normalize();

                    Vec3 velocity = spreadDir.scale(bombV).add(playerVel);

                    projectile.setDeltaMovement(velocity);
                    projectile.setOrientation(look);

                    if (stack.getItem() instanceof FuzedItemMunition) {
                        ItemContainerContents items = stack.getOrDefault(CBCDataComponents.FUZE, ItemContainerContents.EMPTY);
                        projectile.setFuze(items.copyOne());
                    }

                    if (projectile instanceof small_liquid_bomb_projectile liquid) {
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

                    player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                            net.minecraft.sounds.SoundEvents.GENERIC_EXPLODE,
                            net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 2.0F);

                    level.addFreshEntity(projectile);
                    projectile.addUntouchableEntity(player, 2);

                    Vec3 knockback = look.scale(-knockbackForce);
                    player.push(knockback.x, knockback.y + knockbackForce*2/3, knockback.z);
                    player.hurtMarked = true;

                    if (!player.isCreative()) {
                        stack.shrink(1);
                    }

                    player.getCooldowns().addCooldown(this, bombCooldown);

                    return InteractionResultHolder.fail(launcher);
                }
            }
        }

        return InteractionResultHolder.fail(player.getItemInHand(hand));
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.NONE;
    }

    @Nullable
    @Override
    public HumanoidModel.ArmPose getArmPose(ItemStack stack, AbstractClientPlayer player, InteractionHand hand) {
        return HumanoidModel.ArmPose.CROSSBOW_HOLD;
    }
}