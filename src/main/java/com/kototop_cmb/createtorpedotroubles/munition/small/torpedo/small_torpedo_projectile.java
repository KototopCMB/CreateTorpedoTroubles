package com.kototop_cmb.createtorpedotroubles.munition.small.torpedo;

import com.kototop_cmb.createtorpedotroubles.index.ctt_damage_types;
import com.kototop_cmb.createtorpedotroubles.mixin.fuze_accessor;
import com.kototop_cmb.createtorpedotroubles.munition.GuidedFuzeHandler;
import com.kototop_cmb.createtorpedotroubles.munition.ctt_damage_source;

import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.phys.BlockHitResult;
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

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.registries.Registries;
import rbasamoyai.createbigcannons.network.ClientboundPlayBlockHitEffectPacket;
import rbasamoyai.createbigcannons.utils.CBCUtils;

import javax.annotation.Nonnull;

public abstract class small_torpedo_projectile extends FuzedBigCannonProjectile {

    private static final EntityDataAccessor<Integer> TARGET_DEPTH =
            SynchedEntityData.defineId(small_torpedo_projectile.class, EntityDataSerializers.INT);

    protected int burnTicks = 0;

    protected small_torpedo_projectile(EntityType<? extends FuzedBigCannonProjectile> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(TARGET_DEPTH, -1);
    }

    public void setTargetDepth(int depth) {
        this.entityData.set(TARGET_DEPTH, depth);
    }

    public double getTargetDepth() {
        int customDepth = this.entityData.get(TARGET_DEPTH);
        return customDepth > 0 ? customDepth : 2;
    }

    @Override
    protected Vec3 getForces(Vec3 position, Vec3 velocity) {
        Vec3 direction = velocity.normalize();
        double drag = this.getDragForce();
        Vec3 force = Vec3.ZERO;

        small_torpedo_properties props = this.getTorpedoProperties();
        if (burnTicks < props.burnTime() && this.isInWater()) {
            double acceleration = props.acceleration();
            force = force.add(direction.scale(acceleration));

            double targetDepth = this.getTargetDepth();
            int surfaceY = this.getSurfaceY();
            double targetY = surfaceY - targetDepth;
            double currentY = this.getY();
            double verticalSpeed = velocity.y;

            if (currentY < targetY - 0.1) {
                if (currentY < targetY - 0.5) {
                    if (verticalSpeed < 0.03) {
                        Vec3 newVel = velocity.add(0, 0.005, 0);
                        this.setDeltaMovement(newVel);
                    }
                } else {
                    if (verticalSpeed < 0.001) {
                        Vec3 newVel = velocity.add(0, 0.001, 0);
                        this.setDeltaMovement(newVel);
                    }
                }
            } else if (currentY > targetY + 0.1) {
                if (currentY > targetY + 0.5) {
                    if (verticalSpeed > -0.03) {
                        Vec3 newVel = velocity.add(0, -0.0005, 0);
                        this.setDeltaMovement(newVel);
                    }
                } else {
                    if (verticalSpeed > -0.01) {
                        Vec3 newVel = velocity.add(0, -0.001, 0);
                        this.setDeltaMovement(newVel);
                    }
                }
            }
        } else {
            if (burnTicks >= props.burnTime() && this.isInWater()) {
                force = force.add(0, this.getGravity()*0.2, 0);
                return force;
            } else {
                force = force.add(0, this.getGravity(), 0);
                return force;
            }
        }

        force = force.add(direction.scale(-drag));
        return force;
    }

    @Override
    public void tick() {
        super.tick();

        if (!this.level().isClientSide) {
            ItemStack fuze = ((fuze_accessor) this).getFuze();
            if (fuze != null && !fuze.isEmpty() && GuidedFuzeHandler.isGuidedFuze(fuze)) {
                GuidedFuzeHandler.convertToPumpkin(this);
                return;
            }
        }

        small_torpedo_properties props = this.getTorpedoProperties();

        if (burnTicks < props.burnTime() && this.isInWater()) {
            burnTicks++;

            if (this.level().isClientSide) {
                Vec3 dir = this.getOrientation().normalize();
                Vec3 pos = this.position();
                Vec3 back = dir.scale(-1.2);
                Vec3 particleVel = dir.scale(-2.5);
                for (int i = 0; i < 10; i++) {
                    this.level().addAlwaysVisibleParticle(
                            net.minecraft.core.particles.ParticleTypes.BUBBLE,
                            pos.x + back.x + (this.random.nextDouble() - 0.5) * 0.2,
                            pos.y + back.y + (this.random.nextDouble() - 0.5) * 0.2,
                            pos.z + back.z + (this.random.nextDouble() - 0.5) * 0.2,
                            particleVel.x + (this.random.nextDouble() - 0.5) * 0.1,
                            particleVel.y + (this.random.nextDouble() - 0.5) * 0.1,
                            particleVel.z + (this.random.nextDouble() - 0.5) * 0.1
                    );
                }
            }
        }
    }

    private int getSurfaceY() {
        Level level = this.level();
        int y = (int) Math.ceil(this.getY());
        for (int checkY = y; checkY < level.getMaxBuildHeight(); checkY++) {
            if (!level.getFluidState(new net.minecraft.core.BlockPos((int) this.getX(), checkY, (int) this.getZ())).is(Fluids.WATER)) {
                return checkY;
            }
        }
        return level.getSeaLevel();
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("BurnTicks", burnTicks);
        tag.putInt("TargetDepth", this.entityData.get(TARGET_DEPTH));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        burnTicks = tag.getInt("BurnTicks");
        if (tag.contains("TargetDepth")) {
            this.entityData.set(TARGET_DEPTH, tag.getInt("TargetDepth"));
        }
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
        return this.getTorpedoProperties().damage();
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
                        .getHolderOrThrow(ctt_damage_types.SMALL_TORPEDO)
        );
    }

    @Override
    public DamageSource indirectArtilleryFire(boolean bypassArmor) {
        return new ctt_damage_source(
                this.level().registryAccess().registryOrThrow(Registries.DAMAGE_TYPE)
                        .getHolderOrThrow(ctt_damage_types.SMALL_TORPEDO)
        );
    }

    @Nonnull
    @Override
    protected BallisticPropertiesComponent getBallisticProperties() {
        return this.getTorpedoProperties().ballistics();
    }

    protected abstract small_torpedo_properties getTorpedoProperties();
}