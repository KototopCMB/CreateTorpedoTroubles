package com.kototop_cmb.createtorpedotroubles.recipe;

import com.kototop_cmb.createtorpedotroubles.createtorpedotroubles;
import com.kototop_cmb.createtorpedotroubles.index.ctt_data_components;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

public class nitro_fuel_attachment_recipe extends CustomRecipe {

    private static final TagKey<Item> SMALL_ROCKET_TAG =
            TagKey.create(Registries.ITEM, createtorpedotroubles.resource("small_rocket"));

    public nitro_fuel_attachment_recipe(CraftingBookCategory category) {
        super(category);
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        boolean hasRocket = false;
        boolean hasFuel = false;

        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getItem(i);
            if (!stack.isEmpty()) {
                if (stack.is(SMALL_ROCKET_TAG)) {
                    if (hasRocket) return false;
                    if (stack.has(ctt_data_components.NITRO_FUEL.get()) &&
                            stack.getOrDefault(ctt_data_components.NITRO_FUEL.get(), false)) return false;
                    hasRocket = true;
                } else if (stack.getItem() == createtorpedotroubles.NITRO_ROCKET_FUEL.get()) {
                    if (hasFuel) return false;
                    hasFuel = true;
                } else {
                    return false;
                }
            }
        }

        return hasRocket && hasFuel;
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider registries) {
        ItemStack rocket = ItemStack.EMPTY;

        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getItem(i);
            if (!stack.isEmpty() && stack.is(SMALL_ROCKET_TAG)) {
                rocket = stack.copy();
                rocket.setCount(1);
                break;
            }
        }

        if (!rocket.isEmpty()) {
            rocket.set(ctt_data_components.NITRO_FUEL.get(), true);
        }

        return rocket;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ctt_recipe_serializers.NITRO_FUEL_ATTACHMENT.get();
    }
}