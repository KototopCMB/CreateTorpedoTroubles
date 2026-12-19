package com.kototop_cmb.createtorpedotroubles.munition.small.rocket;

import com.kototop_cmb.createtorpedotroubles.Config;
import com.kototop_cmb.createtorpedotroubles.createtorpedotroubles;
import com.kototop_cmb.createtorpedotroubles.index.ctt_damage_types;
import com.kototop_cmb.createtorpedotroubles.index.ctt_entity_types;
import com.kototop_cmb.createtorpedotroubles.mixin.fuze_accessor;
import com.kototop_cmb.createtorpedotroubles.munition.ctt_damage_source;
import com.kototop_cmb.createtorpedotroubles.client.ctt_client_events;
import rbasamoyai.createbigcannons.CreateBigCannons;
import rbasamoyai.createbigcannons.block_armor_properties.BlockArmorPropertiesHandler;
import rbasamoyai.createbigcannons.block_armor_properties.BlockArmorPropertiesProvider;
import rbasamoyai.createbigcannons.config.CBCCfgMunitions;
import rbasamoyai.createbigcannons.config.CBCConfigs;
import rbasamoyai.createbigcannons.munitions.ImpactExplosion;
import rbasamoyai.createbigcannons.munitions.ProjectileContext;
import rbasamoyai.createbigcannons.munitions.big_cannon.FuzedBigCannonProjectile;
import rbasamoyai.createbigcannons.munitions.big_cannon.ProjectileBlock;
import rbasamoyai.createbigcannons.munitions.big_cannon.config.BigCannonFuzePropertiesComponent;
import rbasamoyai.createbigcannons.munitions.big_cannon.config.BigCannonProjectilePropertiesComponent;
import rbasamoyai.createbigcannons.munitions.config.components.BallisticPropertiesComponent;
import rbasamoyai.createbigcannons.munitions.config.components.EntityDamagePropertiesComponent;
import rbasamoyai.createbigcannons.effects.particles.smoke.CannonSmokeParticleData;
import rbasamoyai.createbigcannons.network.ClientboundPlayBlockHitEffectPacket;
import rbasamoyai.createbigcannons.utils.CBCUtils;
import com.kototop_cmb.createtorpedotroubles.munition.GuidedFuzeHandler;
import rbasamoyai.createbigcannons.index.CBCItems;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Items;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;

import javax.annotation.Nonnull;

public abstract class small_rocket_projectile extends FuzedBigCannonProjectile {

    private static final EntityDataAccessor<Boolean> NITRO_FUEL_DATA =
            SynchedEntityData.defineId(small_rocket_projectile.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> BURN_TICKS =
            SynchedEntityData.defineId(small_rocket_projectile.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> SOUND_STARTED =
            SynchedEntityData.defineId(small_rocket_projectile.class, EntityDataSerializers.BOOLEAN);

    protected int burnTicks = 0;
    protected boolean nitroFuel = false;
    protected boolean soundStarted = false;
    private Vec3 prevExhaustPos = null;

    public void setNitroFuel(boolean value) {
        this.nitroFuel = value;
        if (!this.level().isClientSide) {
            this.entityData.set(NITRO_FUEL_DATA, value);
        }
    }

    public boolean isEngineActive() {
        return this.burnTicks < Config.server().smallRocketsBurnTime.get() && !this.isInGround() && !this.isInWater();
    }

    public boolean isTrailDisabled() {
        return this.burnTicks < (0.75*Config.server().smallRocketsBurnTime.get()) && !this.isInGround() && !this.isInWater();
    }

    protected small_rocket_projectile(EntityType<? extends FuzedBigCannonProjectile> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(NITRO_FUEL_DATA, false);
        builder.define(BURN_TICKS, 0);
        builder.define(SOUND_STARTED, false);
    }

    @Override
    protected Vec3 getForces(Vec3 position, Vec3 velocity) {
        Vec3 direction = velocity.normalize();
        double drag = this.getDragForce();
        Vec3 force = Vec3.ZERO;

        if (this.isEngineActive()) {
            double acceleration = Config.server().smallRocketsAcceleration.get();
            if (this.nitroFuel) {
                acceleration *= Config.server().smallRocketsNitroBoost.get();
            }
            if (this.getType() == ctt_entity_types.SMALL_NETHERSTEEL_ROCKET_PROJECTILE.get()) {
                acceleration *= 1.5;
            }
            force = force.add(direction.scale(acceleration));
        }

        force = force.add(0, this.getGravity(), 0);
        force = force.add(direction.scale(-drag));
        return force;
    }

    @Override
    public void tick() {
        if (this.level().isClientSide) {
            this.nitroFuel = this.entityData.get(NITRO_FUEL_DATA);
            this.burnTicks = this.entityData.get(BURN_TICKS);
            this.soundStarted = this.entityData.get(SOUND_STARTED);
        }

        if (!this.level().isClientSide) {
            if (this.isEngineActive()) {
                burnTicks++;
            }
            this.entityData.set(BURN_TICKS, burnTicks);
        }

        super.tick();

        if (!this.level().isClientSide) {
            ItemStack fuze = ((fuze_accessor) this).getFuze();
            if (fuze != null && !fuze.isEmpty() && GuidedFuzeHandler.isGuidedFuze(fuze)) {
                GuidedFuzeHandler.convertToPumpkin(this);
                return;
            }
        }

        /*
        if (!this.level().isClientSide && this.isEngineActive()) {
            Vec3 backDir = this.getOrientation().normalize().reverse();
            Vec3 exhaustPos = this.position().add(backDir.scale(1.25));
            Vec3 exhaustPos2 = this.position().add(backDir.scale(5));
            double radius = 0.25;
            AABB area = new AABB(exhaustPos, exhaustPos2).inflate(radius);

            for (LivingEntity entity : this.level().getEntitiesOfClass(LivingEntity.class, area)) {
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
                if (headStack.is(CBCItems.GAS_MASK.get()) || (entity instanceof Player p && p.isCreative())) continue;

                entity.hurt(entity.damageSources().onFire(), 2.5f);
                entity.setRemainingFireTicks(100);
                entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60, 0));
            }
        }
        */

        if (this.isEngineActive() && !this.soundStarted) {
            this.soundStarted = true;
            if (!this.level().isClientSide) {
                this.entityData.set(SOUND_STARTED, true);
            }
            if (this.level().isClientSide) {
                ctt_client_events.playRocketEngineSound(this);
            }
        }

        if (this.isEngineActive() && !level().isClientSide && level() instanceof ServerLevel serverLevel) {
            Vec3 dir = this.getOrientation().normalize();
            Vec3 pos = this.position();
            Vec3 back = dir.scale(-1.2);
            Vec3 particleVel = dir.scale(-1.25);
            Vec3 currentExhaustPos = pos.add(back);
            int particleCount = 10;

            if (this.nitroFuel) {
                particleVel = dir.scale(-2.5);
                particleCount = 20;
            }

            CannonSmokeParticleData smoke = new CannonSmokeParticleData(
                    12.0f,
                    0.4f,
                    80,
                    0.95f
            );

            for (ServerPlayer player : serverLevel.players()) {
                if (this.prevExhaustPos == null) {
                    for (int i = 0; i < particleCount; i++) {
                        serverLevel.sendParticles(
                                player,
                                smoke,
                                true,
                                currentExhaustPos.x + (this.random.nextDouble() - 0.5) * 0.2,
                                currentExhaustPos.y + (this.random.nextDouble() - 0.5) * 0.2,
                                currentExhaustPos.z + (this.random.nextDouble() - 0.5) * 0.2,
                                0,
                                particleVel.x + (this.random.nextDouble() - 0.5) * 0.1,
                                particleVel.y + (this.random.nextDouble() - 0.5) * 0.1,
                                particleVel.z + (this.random.nextDouble() - 0.5) * 0.1,
                                1.0
                        );
                    }
                } else {
                    for (int i = 1; i <= particleCount; i++) {
                        double t = (double) i / (particleCount - particleCount/5);
                        double ix = this.prevExhaustPos.x - (currentExhaustPos.x - this.prevExhaustPos.x) * t;
                        double iy = this.prevExhaustPos.y - (currentExhaustPos.y - this.prevExhaustPos.y) * t;
                        double iz = this.prevExhaustPos.z - (currentExhaustPos.z - this.prevExhaustPos.z) * t;

                        serverLevel.sendParticles(
                                player,
                                smoke,
                                true,
                                ix + (this.random.nextDouble() - 0.5) * 0.2,
                                iy + (this.random.nextDouble() - 0.5) * 0.2,
                                iz + (this.random.nextDouble() - 0.5) * 0.2,
                                0,
                                particleVel.x + (this.random.nextDouble() - 0.5) * 0.1,
                                particleVel.y + (this.random.nextDouble() - 0.5) * 0.1,
                                particleVel.z + (this.random.nextDouble() - 0.5) * 0.1,
                                1.0
                        );
                    }
                }
            }
            this.prevExhaustPos = currentExhaustPos;
        }

        /* old shitty vanilla smoke
        if (this.isEngineActive() && this.level().isClientSide) {
            Vec3 dir = this.getOrientation().normalize();
            Vec3 pos = this.position();
            Vec3 back = dir.scale(-1.2);
            Vec3 particleVel = dir.scale(-0.75);

            for (int i = 0; i < 10; i++) {
                this.level().addAlwaysVisibleParticle(
                        net.minecraft.core.particles.ParticleTypes.FLAME,
                        pos.x + back.x + (this.random.nextDouble() - 0.5) * 0.2,
                        pos.y + back.y + (this.random.nextDouble() - 0.5) * 0.2,
                        pos.z + back.z + (this.random.nextDouble() - 0.5) * 0.2,
                        particleVel.x + (this.random.nextDouble() - 0.5) * 0.1,
                        particleVel.y + (this.random.nextDouble() - 0.5) * 0.1,
                        particleVel.z + (this.random.nextDouble() - 0.5) * 0.1
                );
                this.level().addAlwaysVisibleParticle(
                        net.minecraft.core.particles.ParticleTypes.SMOKE,
                        pos.x + back.x + (this.random.nextDouble() - 0.5) * 0.2,
                        pos.y + back.y + (this.random.nextDouble() - 0.5) * 0.2,
                        pos.z + back.z + (this.random.nextDouble() - 0.5) * 0.2,
                        particleVel.x + (this.random.nextDouble() - 0.5) * 0.1,
                        particleVel.y + (this.random.nextDouble() - 0.5) * 0.1,
                        particleVel.z + (this.random.nextDouble() - 0.5) * 0.1
                );
            }

        }
        */
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("BurnTicks", burnTicks);
        tag.putBoolean("NitroFuel", nitroFuel);
        tag.putBoolean("SoundStarted", soundStarted);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        burnTicks = tag.getInt("BurnTicks");
        nitroFuel = tag.getBoolean("NitroFuel");
        soundStarted = tag.getBoolean("SoundStarted");
    }

    @Override
    public abstract BlockState getRenderedBlockState();

    @Nonnull
    @Override
    protected BigCannonFuzePropertiesComponent getFuzeProperties() {
        return BigCannonFuzePropertiesComponent.DEFAULT;
    }

    @Nonnull
    @Override
    protected BigCannonProjectilePropertiesComponent getBigCannonProjectileProperties() {
        return BigCannonProjectilePropertiesComponent.DEFAULT;
    }

    @Nonnull
    @Override
    public EntityDamagePropertiesComponent getDamageProperties() {
        return this.getRocketProperties().damage();
    }

    @Override
    protected ImpactResult calculateBlockPenetration(ProjectileContext projectileContext, BlockState state, BlockHitResult blockHitResult) {
        BlockPos pos = blockHitResult.getBlockPos();
        Vec3 hitLoc = blockHitResult.getLocation();

        BallisticPropertiesComponent ballistics = this.getBallisticProperties();
        BlockArmorPropertiesProvider blockArmor = BlockArmorPropertiesHandler.getProperties(state);
        boolean unbreakable = projectileContext.griefState() == CBCCfgMunitions.GriefState.NO_DAMAGE
                || state.getDestroySpeed(this.level(), pos) == -1;

        Vec3 accel = this.getForces(this.position(), this.getDeltaMovement());
        Vec3 curVel = this.getDeltaMovement().add(accel);

        Vec3 normal = CBCUtils.getSurfaceNormalVector(this.level(), blockHitResult);
        double incidence = Math.max(0, curVel.normalize().dot(normal.reverse()));
        double velMag = curVel.length();
        double mass = this.getProjectileMass();
        double bonusMomentum = 1 + Math.max(0, (velMag - CBCConfigs.server().munitions.minVelocityForPenetrationBonus.getF())
                * CBCConfigs.server().munitions.penetrationBonusScale.getF());
        double incidentVel = velMag * incidence;
        double momentum = mass * incidentVel * bonusMomentum;

        double toughness = blockArmor.toughness(this.level(), state, pos, true);
        double toughnessPenalty = toughness - momentum;
        double hardnessPenalty = blockArmor.hardness(this.level(), state, pos, true) - ballistics.penetration();
        double bounceBonus = Math.max(1 - hardnessPenalty, 0);

        double projectileDeflection = ballistics.deflection();
        double baseChance = CBCConfigs.server().munitions.baseProjectileBounceChance.getF();
        double bounceChance = projectileDeflection < 1e-2d || incidence > projectileDeflection
                ? 0
                : Math.max(baseChance, 1 - incidence / projectileDeflection) * bounceBonus;

        boolean surfaceImpact = this.canHitSurface();
        boolean canBounce = CBCConfigs.server().munitions.projectilesCanBounce.get();
        boolean blockBroken = toughnessPenalty < 1e-2d && !unbreakable;
        ImpactResult.KinematicOutcome outcome;
        if (surfaceImpact && canBounce && this.level().getRandom().nextDouble() < bounceChance) {
            outcome = ImpactResult.KinematicOutcome.BOUNCE;
        } else if (blockBroken && !this.level().isClientSide) {
            outcome = ImpactResult.KinematicOutcome.PENETRATE;
        } else {
            outcome = ImpactResult.KinematicOutcome.STOP;
        }
        boolean shatter = surfaceImpact && outcome != ImpactResult.KinematicOutcome.BOUNCE && hardnessPenalty > ballistics.toughness();
        float durabilityPenalty = ((float) Math.max(0, hardnessPenalty) + 1) * (float) toughness / (float) incidentVel;

        state.onProjectileHit(this.level(), state, blockHitResult, this);
        if (!this.level().isClientSide) {
            boolean bounced = outcome == ImpactResult.KinematicOutcome.BOUNCE;
            Vec3 effectNormal;
            if (bounced) {
                double elasticity = 1.7f;
                effectNormal = curVel.subtract(normal.scale(normal.dot(curVel) * elasticity));
            } else {
                effectNormal = curVel.reverse();
            }
            for (BlockState state1 : blockArmor.containedBlockStates(this.level(), state, pos.immutable(), true)) {
                projectileContext.addPlayedEffect(new ClientboundPlayBlockHitEffectPacket(state1, this.getType(), bounced, true,
                        hitLoc.x, hitLoc.y, hitLoc.z, (float) effectNormal.x, (float) effectNormal.y, (float) effectNormal.z));
            }
        }
        if (blockBroken) {
            this.setProjectileMass(incidentVel < 1e-4d ? 0 : Math.max(this.getProjectileMass() - durabilityPenalty, 0));
            this.level().setBlock(pos, Blocks.AIR.defaultBlockState(), ProjectileBlock.UPDATE_ALL_IMMEDIATE);
            if (surfaceImpact) {
                float f = (float) toughness / (float) momentum;
                float overPenetrationPower = f < 0.15f ? 2 - 2 * f : 0;
                if (overPenetrationPower > 0 && outcome == ImpactResult.KinematicOutcome.PENETRATE)
                    projectileContext.queueExplosion(pos, overPenetrationPower/4); //reduced damage
            }
        } else {
            if (outcome == ImpactResult.KinematicOutcome.STOP) {
                this.setProjectileMass(0);
                if (!this.level().isClientSide)
                    this.impactPos = blockHitResult.getBlockPos();
            } else {
                this.setProjectileMass(incidentVel < 1e-4d ? 0 : Math.max(this.getProjectileMass() - durabilityPenalty / 2f, 0));
            }
            Vec3 spallLoc = hitLoc.add(curVel.normalize().scale(2));
            if (!this.level().isClientSide) {
                ImpactExplosion explosion = new ImpactExplosion(this.level(), this, this.indirectArtilleryFire(false),
                        spallLoc.x, spallLoc.y, spallLoc.z, 2, 2, Explosion.BlockInteraction.KEEP);
                CreateBigCannons.handleCustomExplosion(this.level(), explosion);
            }
            SoundType sound = state.getSoundType();
            if (!this.level().isClientSide)
                this.level().playSound(null, spallLoc.x, spallLoc.y, spallLoc.z, sound.getBreakSound(), SoundSource.BLOCKS,
                        sound.getVolume(), sound.getPitch());
        }
        this.massLost = (float) (mass - this.getProjectileMass()) / ballistics.durabilityMass();
        shatter |= this.onImpact(blockHitResult, new ImpactResult(outcome, shatter), projectileContext);
        return new ImpactResult(outcome, shatter);
    }

    @Override
    protected DamageSource getEntityDamage(Entity entity) {
        return new ctt_damage_source(
                entity.level().registryAccess().registryOrThrow(Registries.DAMAGE_TYPE)
                        .getHolderOrThrow(ctt_damage_types.SMALL_ROCKET)
        );
    }

    @Override
    public DamageSource indirectArtilleryFire(boolean bypassArmor) {
        return new ctt_damage_source(
                this.level().registryAccess().registryOrThrow(Registries.DAMAGE_TYPE)
                        .getHolderOrThrow(ctt_damage_types.SMALL_ROCKET)
        );
    }

    @Nonnull
    @Override
    protected BallisticPropertiesComponent getBallisticProperties() {
        return this.getRocketProperties().ballistics();
    }

    protected abstract small_rocket_properties getRocketProperties();
}