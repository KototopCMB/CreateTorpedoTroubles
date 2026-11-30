package com.kototop_cmb.createtorpedotroubles.recipe;

import com.kototop_cmb.createtorpedotroubles.createtorpedotroubles;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;

import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ctt_recipe_serializers {

    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, createtorpedotroubles.MODID);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<nitro_fuel_attachment_recipe>> NITRO_FUEL_ATTACHMENT =
            RECIPE_SERIALIZERS.register("nitro_fuel_attachment",
                    () -> new SimpleCraftingRecipeSerializer<>(nitro_fuel_attachment_recipe::new));

    public static void register() {}
}