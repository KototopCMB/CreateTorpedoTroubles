package com.kototop_cmb.createtorpedotroubles.item.munitions.small.torpedo;

import com.kototop_cmb.createtorpedotroubles.index.ctt_data_components;
import com.kototop_cmb.createtorpedotroubles.index.ctt_menu_types;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.item.ItemStack;
import rbasamoyai.createbigcannons.base.ItemStackServerData;
import rbasamoyai.createbigcannons.munitions.fuzes.AbstractFuzeContainer;

public class torpedo_depth_container extends AbstractFuzeContainer {

    public static torpedo_depth_container getServerMenu(int id, Inventory playerInv, ItemStack stack) {
        return new torpedo_depth_container(
                ctt_menu_types.SET_TORPEDO_DEPTH.get(),
                id,
                new ItemStackServerData(stack, ctt_data_components.TORPEDO_DEPTH.get()),
                ItemStack.EMPTY
        );
    }

    public static torpedo_depth_container getClientMenu(MenuType<torpedo_depth_container> type, int id, Inventory playerInv, RegistryFriendlyByteBuf buf) {
        ContainerData data = new SimpleContainerData(1);
        data.set(0, buf.readVarInt());
        return new torpedo_depth_container(type, id, data, ItemStack.STREAM_CODEC.decode(buf));
    }

    protected torpedo_depth_container(MenuType<? extends torpedo_depth_container> type, int windowId, ContainerData data, ItemStack stackToRender) {
        super(type, windowId, data, stackToRender);
    }
}