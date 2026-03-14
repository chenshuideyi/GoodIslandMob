package com.csdy.good_island_mob.mob;

import com.csdy.good_island_mob.mob.goal.GoodIslandMobAttackGoal;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

import javax.annotation.Nullable;

@Getter @Setter
public class GoodIslandMob extends PathfinderMob implements GeoEntity {

    private static final EntityDataAccessor<Integer> DATA_LEVEL =
            SynchedEntityData.defineId(GoodIslandMob.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> DATA_IS_ATTACKING =
            SynchedEntityData.defineId(GoodIslandMob.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DATA_IS_HOSTILE =
            SynchedEntityData.defineId(GoodIslandMob.class, EntityDataSerializers.BOOLEAN);
    
    private boolean isHostile;
    private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);

    public GoodIslandMob(EntityType<? extends PathfinderMob> type, Level world, boolean isHostile) {
        super(type, world);
        this.setHostile(isHostile);
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllerRegistrar) {
        controllerRegistrar.add(new AnimationController<>(this, "controller", 5, event -> {
            if (this.getIsAttacking()) {
                return event.setAndContinue(RawAnimation.begin().thenPlay("attack"));
            }
            if (event.isMoving()) {
                return event.setAndContinue(RawAnimation.begin().thenLoop("walk"));
            }
            return event.setAndContinue(RawAnimation.begin().thenLoop("idle"));
        }));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return geoCache;
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_LEVEL, 1);
        this.entityData.define(DATA_IS_ATTACKING, false);
        this.entityData.define(DATA_IS_HOSTILE, false);
    }

    public void setMobLevel(int level) {
        this.entityData.set(DATA_LEVEL, level);
        this.refreshStatsByLevel(level);
        this.updateMobName(this.getMobLevel());
    }

    public int getMobLevel() {
        return this.entityData.get(DATA_LEVEL);
    }

    public void setIsAttacking(boolean attacking) {
        this.entityData.set(DATA_IS_ATTACKING, attacking);
    }

    public boolean getIsAttacking() {
        return this.entityData.get(DATA_IS_ATTACKING);
    }

    public void setHostile(boolean hostile) {
        this.entityData.set(DATA_IS_HOSTILE, hostile);
    }

    public boolean isHostile() {
        return this.entityData.get(DATA_IS_HOSTILE);
    }

    private void refreshStatsByLevel(int level) {
        double multiplier = 1.0 + (level - 1) * 0.1;

        var healthAttr = this.getAttribute(Attributes.MAX_HEALTH);
        if (healthAttr != null) {
            healthAttr.setBaseValue(20.0 * multiplier);
            this.setHealth((float) (20.0 * multiplier));
        }


        var attackAttr = this.getAttribute(Attributes.ATTACK_DAMAGE);
        if (attackAttr != null) {
            attackAttr.setBaseValue(4.0 * multiplier);
        }
    }

    private void updateMobName(int level) {
        net.minecraft.network.chat.MutableComponent nameComponent = this.getType().getDescription().copy()
                .append(" LV")
                .append(String.valueOf(level));


        this.setCustomName(nameComponent);
        this.setCustomNameVisible(true);
    }

    @Override
    public boolean shouldShowName() {
        return true;
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new GoodIslandMobAttackGoal(this, 1.0D, false));
        this.goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true) {
            @Override
            public boolean canUse() {
                return isHostile() && super.canUse();
            }
        });
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this).setAlertOthers());

    }

    public static AttributeSupplier.Builder createAttributes() {
        AttributeSupplier.Builder builder = Mob.createMobAttributes();
        builder = builder.add(Attributes.MOVEMENT_SPEED, 0.5);
        builder = builder.add(Attributes.MAX_HEALTH, 20);
        builder = builder.add(Attributes.ATTACK_DAMAGE, 6);
        builder = builder.add(Attributes.ATTACK_SPEED, 1);
        builder = builder.add(Attributes.ATTACK_KNOCKBACK, 1);
        builder = builder.add(Attributes.FOLLOW_RANGE, 20);
        return builder;
    }

}
