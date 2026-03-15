package com.csdy.good_island_mob.mob.goal;

import com.csdy.good_island_mob.mob.GoodIslandMob;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.phys.AABB;

// FUCK U distanceToSqr
public class GoodIslandMobAttackGoal extends MeleeAttackGoal {

    private int attackDelayTicks = -1;
    private final GoodIslandMob mob;

    public GoodIslandMobAttackGoal(GoodIslandMob mob, double speed, boolean followingTarget) {
        super(mob, speed, followingTarget);
        this.mob = mob;
    }

    // 重新定义攻击判定框的获取方式，方便复用
    private AABB getAttackBoundingBox() {
        // 向四周扩展 2.5 格，向上扩展 1 格，确保手够长且能打到贴脸目标
        return this.mob.getBoundingBox().inflate(2.5D, 1.0D, 2.5D);
    }

    @Override
    protected void checkAndPerformAttack(LivingEntity target, double distanceSq) {
        // 只有在攻击冷却结束时才进行范围判定
        if (this.getTicksUntilNextAttack() <= 0) {
            // 如果玩家的碰撞箱碰到了我们的攻击判定框
            if (this.getAttackBoundingBox().intersects(target.getBoundingBox())) {
                this.resetAttackCooldown();
                this.attackDelayTicks = 10; // 10 tick 延迟后造成伤害
                this.mob.triggerAnim("controller", "attack_trigger");
            }
        }
    }

    private void performDelayedAttack() {
        LivingEntity target = this.mob.getTarget();
        if (target != null && target.isAlive()) {
            // 伤害判定的范围可以比挥拳判定的范围稍微再大一点点（+0.5D），防止玩家在 10 tick 内跑太快
            AABB damageBox = this.getAttackBoundingBox().inflate(0.5D);

            if (damageBox.intersects(target.getBoundingBox())) {
                this.mob.doHurtTarget(target);
                this.mob.swing(InteractionHand.MAIN_HAND);
                System.out.println("命中！(AABB 判定成功)");
            } else {
                // 仅用于调试输出
                double dx = this.mob.getX() - target.getX();
                double dz = this.mob.getZ() - target.getZ();
                System.out.println("未命中！判定框未接触。实际水平平方距离: " + (dx * dx + dz * dz));
            }
        }
    }

    @Override
    public void tick() {
        super.tick(); // 维持原版 MeleeAttackGoal 的目标追踪逻辑

        if (this.attackDelayTicks > 0) {
            this.attackDelayTicks--;
            if (this.attackDelayTicks == 0) {
                performDelayedAttack();
                this.attackDelayTicks = -1;
            }
        }
    }

    @Override
    protected double getAttackReachSqr(LivingEntity target) {
        // 因为我们改用了 AABB 判定，这个原版方法基本用不到了
        // 但为了保险，返回一个较大的值避免被父类逻辑干扰
        return 100.0D;
    }
}