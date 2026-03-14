package com.csdy.good_island_mob.mob.goal;

import com.csdy.good_island_mob.mob.GoodIslandMob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;

public class GoodIslandMobAttackGoal extends MeleeAttackGoal {

    private int attackDelayTicks = -1;
    private final GoodIslandMob mob;

    public GoodIslandMobAttackGoal(GoodIslandMob mob, double speed, boolean followingTarget) {
        super(mob, speed, followingTarget);
        this.mob = mob;
    }


    @Override
    public void tick() {
        super.tick();
        if (this.attackDelayTicks > 0) {
            this.attackDelayTicks--;

            if (this.attackDelayTicks == 0) {
                this.mob.setIsAttacking(true);
                performDelayedAttack();
            }
        }
    }

    private void performDelayedAttack() {
        LivingEntity target = this.mob.getTarget();
        if (target != null && target.isAlive()) {
            double distanceSq = this.mob.distanceToSqr(target);
            double distance = Math.sqrt(distanceSq) - (this.mob.getBbWidth() / 2.0) - (target.getBbWidth() / 2.0);
            if (distance <= 0.5) this.mob.doHurtTarget(target);
            this.mob.setIsAttacking(false);
        }
    }

}
