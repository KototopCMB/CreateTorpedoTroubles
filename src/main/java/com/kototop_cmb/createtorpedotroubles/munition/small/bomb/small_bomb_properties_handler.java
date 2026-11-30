package com.kototop_cmb.createtorpedotroubles.munition.small.bomb;

import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.kototop_cmb.createtorpedotroubles.munition.small.rocket.small_rocket_properties;
import rbasamoyai.createbigcannons.munitions.config.EntityPropertiesTypeHandler;
import rbasamoyai.createbigcannons.munitions.config.components.BallisticPropertiesComponent;
import rbasamoyai.createbigcannons.munitions.config.components.EntityDamagePropertiesComponent;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.entity.EntityType;

public class small_bomb_properties_handler extends EntityPropertiesTypeHandler<small_bomb_properties> {

    private static final small_bomb_properties DEFAULT = new small_bomb_properties(
            BallisticPropertiesComponent.DEFAULT,
            EntityDamagePropertiesComponent.DEFAULT,
            3.0F,
            25,
            0.25f,
            125,
            125,
            0.5f,
            240,
            5.0f
    );

    @Override
    protected small_bomb_properties parseJson(ResourceLocation location, JsonObject obj) throws JsonParseException {
        String id = location.toString();
        BallisticPropertiesComponent ballistics = BallisticPropertiesComponent.fromJson(id, obj);
        EntityDamagePropertiesComponent damage = EntityDamagePropertiesComponent.fromJson(id, obj);
        float explosivePower = GsonHelper.getAsFloat(obj, "explosive_power", 2.0F);
        int shrapnelCount = GsonHelper.getAsInt(obj, "shrapnel_count", 25);
        float shrapnelSpread = GsonHelper.getAsFloat(obj, "shrapnel_spread", 0.25f);
        int mBPerFluidBlob = GsonHelper.getAsInt(obj, "mBPerFluidBlob", 125);
        int mBPerAoeRadius = GsonHelper.getAsInt(obj, "mBPerAoeRadius", 125);
        float fluidBlobSpread = GsonHelper.getAsFloat(obj, "fluidBlobSpread", 0.5f);
        int smokeDuration = GsonHelper.getAsInt(obj, "smoke_duration", 240);
        float smokeScale = GsonHelper.getAsFloat(obj, "smoke_scale", 5.0f);
        return new small_bomb_properties(ballistics, damage, explosivePower,
                shrapnelCount, shrapnelSpread, mBPerFluidBlob, mBPerAoeRadius, fluidBlobSpread, smokeDuration, smokeScale);
    }

    @Override
    protected small_bomb_properties readPropertiesFromNetwork(EntityType<?> entityType, FriendlyByteBuf buf) {
        BallisticPropertiesComponent ballistics = BallisticPropertiesComponent.fromNetwork(buf);
        EntityDamagePropertiesComponent damage = EntityDamagePropertiesComponent.fromNetwork(buf);
        float explosivePower = buf.readFloat();
        int shrapnelCount = buf.readInt();
        float shrapnelSpread = buf.readFloat();
        int mBPerFluidBlob = buf.readInt();
        int mBPerAoeRadius = buf.readInt();
        float fluidBlobSpread = buf.readFloat();
        int smokeDuration = buf.readInt();
        float smokeScale = buf.readFloat();
        return new small_bomb_properties(ballistics, damage, explosivePower, shrapnelCount, shrapnelSpread, mBPerFluidBlob, mBPerAoeRadius, fluidBlobSpread, smokeDuration, smokeScale);
    }

    @Override
    protected void writePropertiesToNetwork(small_bomb_properties properties, FriendlyByteBuf buf) {
        properties.ballistics().toNetwork(buf);
        properties.damage().toNetwork(buf);
        buf.writeFloat(properties.explosivePower());
        buf.writeInt(properties.shrapnelCount());
        buf.writeFloat(properties.shrapnelSpread());
        buf.writeInt(properties.mBPerFluidBlob());
        buf.writeInt(properties.mBPerAoeRadius());
        buf.writeFloat(properties.fluidBlobSpread());
        buf.writeInt(properties.smokeDuration());
        buf.writeFloat(properties.smokeScale());
    }

    @Override
    protected small_bomb_properties getNoPropertiesValue() {
        return DEFAULT;
    }
}