package com.kototop_cmb.createtorpedotroubles.munition.small.torpedo;

import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import rbasamoyai.createbigcannons.munitions.config.EntityPropertiesTypeHandler;
import rbasamoyai.createbigcannons.munitions.config.components.BallisticPropertiesComponent;
import rbasamoyai.createbigcannons.munitions.config.components.EntityDamagePropertiesComponent;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.entity.EntityType;

public class small_torpedo_properties_handler extends EntityPropertiesTypeHandler<small_torpedo_properties> {

    private static final small_torpedo_properties DEFAULT = new small_torpedo_properties(
            BallisticPropertiesComponent.DEFAULT,
            EntityDamagePropertiesComponent.DEFAULT,
            5.0F,
            0.15,
            900,
            2
    );

    @Override
    protected small_torpedo_properties parseJson(ResourceLocation location, JsonObject obj) throws JsonParseException {
        String id = location.toString();
        BallisticPropertiesComponent ballistics = BallisticPropertiesComponent.fromJson(id, obj);
        EntityDamagePropertiesComponent damage = EntityDamagePropertiesComponent.fromJson(id, obj);
        float explosivePower = GsonHelper.getAsFloat(obj, "explosive_power", 5.0F);
        double acceleration = GsonHelper.getAsDouble(obj, "acceleration", 0.15);
        int burnTime = GsonHelper.getAsInt(obj, "burn_time", 900);
        double targetDepth = GsonHelper.getAsDouble(obj, "target_depth", 2);
        return new small_torpedo_properties(ballistics, damage, explosivePower, acceleration, burnTime, targetDepth);
    }

    @Override
    protected small_torpedo_properties readPropertiesFromNetwork(EntityType<?> entityType, FriendlyByteBuf buf) {
        BallisticPropertiesComponent ballistics = BallisticPropertiesComponent.fromNetwork(buf);
        EntityDamagePropertiesComponent damage = EntityDamagePropertiesComponent.fromNetwork(buf);
        float explosivePower = buf.readFloat();
        double acceleration = buf.readDouble();
        int burnTime = buf.readInt();
        double targetDepth = buf.readDouble();
        return new small_torpedo_properties(ballistics, damage, explosivePower, acceleration, burnTime, targetDepth);
    }

    @Override
    protected void writePropertiesToNetwork(small_torpedo_properties properties, FriendlyByteBuf buf) {
        properties.ballistics().toNetwork(buf);
        properties.damage().toNetwork(buf);
        buf.writeFloat(properties.explosivePower());
        buf.writeDouble(properties.acceleration());
        buf.writeInt(properties.burnTime());
        buf.writeDouble(properties.targetDepth());
    }

    @Override
    protected small_torpedo_properties getNoPropertiesValue() {
        return DEFAULT;
    }
}