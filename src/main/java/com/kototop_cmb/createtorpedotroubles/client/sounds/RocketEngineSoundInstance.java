package com.kototop_cmb.createtorpedotroubles.client.sounds;

import com.kototop_cmb.createtorpedotroubles.Config;
import com.kototop_cmb.createtorpedotroubles.munition.small.rocket.small_rocket_projectile;
import rbasamoyai.createbigcannons.effects.sounds.HasAirAbsorptionSound;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;

public class RocketEngineSoundInstance extends AbstractTickableSoundInstance implements HasAirAbsorptionSound {

    private final LocalPlayer player;
    private final small_rocket_projectile rocket;
    private final double radius;
    private float basePitch;
    private int fadeTicks;
    private float volumeMultiplier;
    private float rocketEngineMaxPitch;
    private float rocketEngineMinPitch;

    @Override
    public SoundInstance.Attenuation getAttenuation() {
        return SoundInstance.Attenuation.NONE;
    }

    public RocketEngineSoundInstance(SoundEvent sound, RandomSource random, LocalPlayer player,
                                     small_rocket_projectile rocket, double radius) {
        super(sound, SoundSource.HOSTILE, random);
        this.player = player;
        this.rocket = rocket;
        this.radius = Config.client().rocketEngineMaxDistance.get();
        this.looping = true;
        Vec3 pos = rocket.position();
        this.x = pos.x;
        this.y = pos.y;
        this.z = pos.z;
        this.basePitch = 0.95f + rocket.level().random.nextFloat() * 0.3f;
        this.volume = 1.0f;
        this.fadeTicks = 0;
        this.volumeMultiplier = Config.client().rocketEngineVolume.get().floatValue();
        this.rocketEngineMaxPitch = Config.client().rocketEngineMaxPitch.get().floatValue();
        this.rocketEngineMinPitch = Config.client().rocketEngineMinPitch.get().floatValue();
    }

    @Override
    public void tick() {
        if (this.player.isRemoved() || this.rocket.isRemoved()) {
            this.stop();
            return;
        }

        if (this.rocket.isInGround() || this.rocket.isInWater() || !this.rocket.isEngineActive()) {
            if (this.fadeTicks < 20) {
                this.fadeTicks ++;
                this.volume *= 0.8f;
            } else if (this.fadeTicks >= 20) {
                this.stop();
                return;
            }
        } else {
            Vec3 pos = this.rocket.position();

            this.x = pos.x;
            this.y = pos.y;
            this.z = pos.z;

            double distSqr = this.player.distanceToSqr(pos);
            double intensity = (1.0 - distSqr / (radius * radius)) * this.volumeMultiplier;
            this.volume = Mth.clamp((float) intensity, 0.0f, this.volumeMultiplier);

            Vec3 rocketVel = this.rocket.getDeltaMovement();
            Vec3 playerDir = this.player.position().subtract(pos);
            float alignment = (float) rocketVel.normalize().dot(playerDir.normalize());

            float velSqr = (float) rocketVel.lengthSqr();
            float pitchShift = Math.min(velSqr / 25.0f, 1.0f) * alignment;
            this.pitch = Mth.clamp(this.basePitch + pitchShift, this.rocketEngineMinPitch, this.rocketEngineMaxPitch);
        }
    }

    @Override
    public float getAirAbsorption() {
        return 0.0f;
    }
}