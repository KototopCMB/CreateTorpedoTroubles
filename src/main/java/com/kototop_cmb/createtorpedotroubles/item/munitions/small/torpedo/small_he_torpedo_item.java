package com.kototop_cmb.createtorpedotroubles.item.munitions.small.torpedo;

import com.kototop_cmb.createtorpedotroubles.index.ctt_data_components;
import com.kototop_cmb.createtorpedotroubles.index.ctt_menu_types;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import rbasamoyai.createbigcannons.munitions.FuzedItemMunition;

import java.util.List;

public class small_he_torpedo_item extends Item implements FuzedItemMunition, MenuProvider {
    public static final int DEFAULT_DEPTH = 2;

    public small_he_torpedo_item(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player instanceof ServerPlayer splayer && player.mayBuild()) {
            if (!stack.has(ctt_data_components.TORPEDO_DEPTH.get())) {
                stack.set(ctt_data_components.TORPEDO_DEPTH.get(), DEFAULT_DEPTH);
            }
            int depth = stack.getOrDefault(ctt_data_components.TORPEDO_DEPTH.get(), DEFAULT_DEPTH);

            ctt_menu_types.SET_TORPEDO_DEPTH.open(splayer, this.getDisplayName(), this, buf -> {
                buf.writeVarInt(depth);
                ItemStack.STREAM_CODEC.encode(buf, new ItemStack(this));
            });
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    @Override
    public AbstractContainerMenu createMenu(int windowId, Inventory playerInv, Player player) {
        ItemStack stack = player.getMainHandItem();
        if (!(stack.getItem() instanceof small_he_torpedo_item)) {
            stack = player.getOffhandItem();
        }
        return torpedo_depth_container.getServerMenu(windowId, playerInv, stack);
    }

    @Override
    public Component getDisplayName() {
        return this.getDescription();
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext ctx, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, ctx, tooltip, flag);
        int depth = stack.getOrDefault(ctt_data_components.TORPEDO_DEPTH.get(), DEFAULT_DEPTH);
        tooltip.add(Component.translatable("item.createtorpedotroubles.torpedo.tooltip.depth", depth)
                .withStyle(ChatFormatting.GRAY));
    }
}