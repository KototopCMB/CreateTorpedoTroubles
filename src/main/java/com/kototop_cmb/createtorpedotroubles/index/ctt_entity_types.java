package com.kototop_cmb.createtorpedotroubles.index;

import com.kototop_cmb.createtorpedotroubles.client.render.small_munitions_renderer;
import com.kototop_cmb.createtorpedotroubles.ctt_registrate;
import com.kototop_cmb.createtorpedotroubles.munition.small.bomb.*;
import com.kototop_cmb.createtorpedotroubles.munition.small.rocket.*;
import com.kototop_cmb.createtorpedotroubles.munition.small.torpedo.small_he_torpedo_projectile;
import com.kototop_cmb.createtorpedotroubles.munition.small.torpedo.small_torpedo_properties_handler;
import com.tterrag.registrate.util.entry.EntityEntry;
import com.tterrag.registrate.util.nullness.NonNullConsumer;
import rbasamoyai.createbigcannons.munitions.config.MunitionPropertiesHandler;
import rbasamoyai.createbigcannons.multiloader.EntityTypeConfigurator;
import rbasamoyai.ritchiesprojectilelib.RPLTags;

import net.minecraft.world.entity.MobCategory;

import java.util.function.Consumer;

public class ctt_entity_types {

    public static final small_rocket_properties_handler SMALL_HE_ROCKET_PROJECTILE_HANDLER = new small_rocket_properties_handler();
    public static final small_rocket_properties_handler SMALL_SHRAPNEL_ROCKET_PROJECTILE_HANDLER = new small_rocket_properties_handler();
    public static final small_rocket_properties_handler SMALL_SMOKE_ROCKET_PROJECTILE_HANDLER = new small_rocket_properties_handler();
    public static final small_rocket_properties_handler SMALL_LIQUID_ROCKET_PROJECTILE_HANDLER = new small_rocket_properties_handler();
    public static final small_rocket_properties_handler SMALL_APHE_ROCKET_PROJECTILE_HANDLER = new small_rocket_properties_handler();
    public static final small_rocket_properties_handler SMALL_NETHERSTEEL_ROCKET_PROJECTILE_HANDLER = new small_rocket_properties_handler();

    public static final small_bomb_properties_handler SMALL_HE_BOMB_PROJECTILE_HANDLER = new small_bomb_properties_handler();
    public static final small_bomb_properties_handler SMALL_SHRAPNEL_BOMB_PROJECTILE_HANDLER = new small_bomb_properties_handler();
    public static final small_bomb_properties_handler SMALL_SMOKE_BOMB_PROJECTILE_HANDLER = new small_bomb_properties_handler();
    public static final small_bomb_properties_handler SMALL_LIQUID_BOMB_PROJECTILE_HANDLER = new small_bomb_properties_handler();
    public static final small_bomb_properties_handler SMALL_APHE_BOMB_PROJECTILE_HANDLER = new small_bomb_properties_handler();

    public static final small_torpedo_properties_handler SMALL_HE_TORPEDO_PROJECTILE_HANDLER = new small_torpedo_properties_handler();



    public static final EntityEntry<small_he_rocket_projectile> SMALL_HE_ROCKET_PROJECTILE =
            ctt_registrate.REGISTRATE
                    .entity("small_he_rocket_projectile", small_he_rocket_projectile::new, MobCategory.MISC)
                    .properties(configure(c -> c.size(0.8f, 0.8f).fireImmune().updateInterval(1).updateVelocity(false).trackingRange(24)))
                    .renderer(() -> small_munitions_renderer::new)
                    .tag(RPLTags.PRECISE_MOTION)
                    .onRegister((type) -> MunitionPropertiesHandler.registerProjectileHandler(type, SMALL_HE_ROCKET_PROJECTILE_HANDLER))
                    .register();

    public static final EntityEntry<small_shrapnel_rocket_projectile> SMALL_SHRAPNEL_ROCKET_PROJECTILE =
            ctt_registrate.REGISTRATE
                    .entity("small_shrapnel_rocket_projectile", small_shrapnel_rocket_projectile::new, MobCategory.MISC)
                    .properties(configure(c -> c.size(0.8f, 0.8f).fireImmune().updateInterval(1).updateVelocity(false).trackingRange(24)))
                    .renderer(() -> small_munitions_renderer::new)
                    .tag(RPLTags.PRECISE_MOTION)
                    .onRegister((type) -> MunitionPropertiesHandler.registerProjectileHandler(type, SMALL_SHRAPNEL_ROCKET_PROJECTILE_HANDLER))
                    .register();

    public static final EntityEntry<small_smoke_rocket_projectile> SMALL_SMOKE_ROCKET_PROJECTILE =
            ctt_registrate.REGISTRATE
                    .entity("small_smoke_rocket_projectile", small_smoke_rocket_projectile::new, MobCategory.MISC)
                    .properties(configure(c -> c.size(0.8f, 0.8f).fireImmune().updateInterval(1).updateVelocity(false).trackingRange(24)))
                    .renderer(() -> small_munitions_renderer::new)
                    .tag(RPLTags.PRECISE_MOTION)
                    .onRegister((type) -> MunitionPropertiesHandler.registerProjectileHandler(type, SMALL_SMOKE_ROCKET_PROJECTILE_HANDLER))
                    .register();

    public static final EntityEntry<small_liquid_rocket_projectile> SMALL_LIQUID_ROCKET_PROJECTILE =
            ctt_registrate.REGISTRATE
                    .entity("small_liquid_rocket_projectile", small_liquid_rocket_projectile::new, MobCategory.MISC)
                    .properties(configure(c -> c.size(0.8f, 0.8f).fireImmune().updateInterval(1).updateVelocity(false).trackingRange(24)))
                    .renderer(() -> small_munitions_renderer::new)
                    .tag(RPLTags.PRECISE_MOTION)
                    .onRegister((type) -> MunitionPropertiesHandler.registerProjectileHandler(type, SMALL_LIQUID_ROCKET_PROJECTILE_HANDLER))
                    .register();

    public static final EntityEntry<small_aphe_rocket_projectile> SMALL_APHE_ROCKET_PROJECTILE =
            ctt_registrate.REGISTRATE
                    .entity("small_aphe_rocket_projectile", small_aphe_rocket_projectile::new, MobCategory.MISC)
                    .properties(configure(c -> c.size(0.8f, 0.8f).fireImmune().updateInterval(1).updateVelocity(false).trackingRange(24)))
                    .renderer(() -> small_munitions_renderer::new)
                    .tag(RPLTags.PRECISE_MOTION)
                    .onRegister((type) -> MunitionPropertiesHandler.registerProjectileHandler(type, SMALL_APHE_ROCKET_PROJECTILE_HANDLER))
                    .register();

    public static final EntityEntry<small_nethersteel_rocket_projectile> SMALL_NETHERSTEEL_ROCKET_PROJECTILE =
            ctt_registrate.REGISTRATE
                    .entity("small_nethersteel_rocket_projectile", small_nethersteel_rocket_projectile::new, MobCategory.MISC)
                    .properties(configure(c -> c.size(0.8f, 0.8f).fireImmune().updateInterval(1).updateVelocity(false).trackingRange(24)))
                    .renderer(() -> small_munitions_renderer::new)
                    .tag(RPLTags.PRECISE_MOTION)
                    .onRegister((type) -> MunitionPropertiesHandler.registerProjectileHandler(type, SMALL_NETHERSTEEL_ROCKET_PROJECTILE_HANDLER))
                    .register();

    public static final EntityEntry<small_he_bomb_projectile> SMALL_HE_BOMB_PROJECTILE =
            ctt_registrate.REGISTRATE
                    .entity("small_he_bomb_projectile", small_he_bomb_projectile::new, MobCategory.MISC)
                    .properties(configure(c -> c.size(0.8f, 0.8f).fireImmune().updateInterval(1).updateVelocity(false).trackingRange(24)))
                    .renderer(() -> small_munitions_renderer::new)
                    .tag(RPLTags.PRECISE_MOTION)
                    .onRegister((type) -> MunitionPropertiesHandler.registerProjectileHandler(type, SMALL_HE_BOMB_PROJECTILE_HANDLER))
                    .register();

    public static final EntityEntry<small_shrapnel_bomb_projectile> SMALL_SHRAPNEL_BOMB_PROJECTILE =
            ctt_registrate.REGISTRATE
                    .entity("small_shrapnel_bomb_projectile", small_shrapnel_bomb_projectile::new, MobCategory.MISC)
                    .properties(configure(c -> c.size(0.8f, 0.8f).fireImmune().updateInterval(1).updateVelocity(false).trackingRange(24)))
                    .renderer(() -> small_munitions_renderer::new)
                    .tag(RPLTags.PRECISE_MOTION)
                    .onRegister((type) -> MunitionPropertiesHandler.registerProjectileHandler(type, SMALL_SHRAPNEL_BOMB_PROJECTILE_HANDLER))
                    .register();

    public static final EntityEntry<small_smoke_bomb_projectile> SMALL_SMOKE_BOMB_PROJECTILE =
            ctt_registrate.REGISTRATE
                    .entity("small_smoke_bomb_projectile", small_smoke_bomb_projectile::new, MobCategory.MISC)
                    .properties(configure(c -> c.size(0.8f, 0.8f).fireImmune().updateInterval(1).updateVelocity(false).trackingRange(24)))
                    .renderer(() -> small_munitions_renderer::new)
                    .tag(RPLTags.PRECISE_MOTION)
                    .onRegister((type) -> MunitionPropertiesHandler.registerProjectileHandler(type, SMALL_SMOKE_BOMB_PROJECTILE_HANDLER))
                    .register();

    public static final EntityEntry<small_liquid_bomb_projectile> SMALL_LIQUID_BOMB_PROJECTILE =
            ctt_registrate.REGISTRATE
                    .entity("small_liquid_bomb_projectile", small_liquid_bomb_projectile::new, MobCategory.MISC)
                    .properties(configure(c -> c.size(0.8f, 0.8f).fireImmune().updateInterval(1).updateVelocity(false).trackingRange(24)))
                    .renderer(() -> small_munitions_renderer::new)
                    .tag(RPLTags.PRECISE_MOTION)
                    .onRegister((type) -> MunitionPropertiesHandler.registerProjectileHandler(type, SMALL_LIQUID_BOMB_PROJECTILE_HANDLER))
                    .register();

    public static final EntityEntry<small_aphe_bomb_projectile> SMALL_APHE_BOMB_PROJECTILE =
            ctt_registrate.REGISTRATE
                    .entity("small_aphe_bomb_projectile", small_aphe_bomb_projectile::new, MobCategory.MISC)
                    .properties(configure(c -> c.size(0.8f, 0.8f).fireImmune().updateInterval(1).updateVelocity(false).trackingRange(24)))
                    .renderer(() -> small_munitions_renderer::new)
                    .tag(RPLTags.PRECISE_MOTION)
                    .onRegister((type) -> MunitionPropertiesHandler.registerProjectileHandler(type, SMALL_APHE_BOMB_PROJECTILE_HANDLER))
                    .register();

    public static final EntityEntry<small_he_torpedo_projectile> SMALL_HE_TORPEDO_PROJECTILE =
            ctt_registrate.REGISTRATE
                    .entity("small_he_torpedo_projectile", small_he_torpedo_projectile::new, MobCategory.MISC)
                    .properties(configure(c -> c.size(0.8f, 0.8f).fireImmune().updateInterval(1).updateVelocity(false).trackingRange(24)))
                    .renderer(() -> small_munitions_renderer::new)
                    .tag(RPLTags.PRECISE_MOTION)
                    .onRegister((type) -> MunitionPropertiesHandler.registerProjectileHandler(type, SMALL_HE_TORPEDO_PROJECTILE_HANDLER))
                    .register();

    private static <T> NonNullConsumer<T> configure(Consumer<EntityTypeConfigurator> cons) {
        return (b) -> cons.accept(EntityTypeConfigurator.of(b));
    }

    public static void register() {
    }
}