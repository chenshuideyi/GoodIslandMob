package com.csdy.good_island_mob.event;

import com.csdy.good_island_mob.GoodIslandMobModMain;
import com.csdy.good_island_mob.mob.GoodIslandMob;
import net.minecraft.core.BlockPos;
import net.minecraftforge.event.entity.living.MobSpawnEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = GoodIslandMobModMain.MODID)
public class MobStrengthHandler {

    @SubscribeEvent
    public static void onMobSpawn(MobSpawnEvent.FinalizeSpawn event) {

        if (!event.getLevel().isClientSide() && event.getEntity() instanceof GoodIslandMob mob) {
            BlockPos spawnPos = event.getLevel().getLevel().getSharedSpawnPos();
            BlockPos mobPos = mob.blockPosition();


            double distance = Math.sqrt(mobPos.distSqr(spawnPos));

            int calculatedLevel = 1 + (int)(distance / 200.0);
            calculatedLevel = Math.min(calculatedLevel, 20);

            mob.setMobLevel(calculatedLevel);
        }
    }

}
