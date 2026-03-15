package com.csdy.good_island_mob.event;

import com.csdy.good_island_mob.GoodIslandMobModMain;
import com.csdy.good_island_mob.SoundPlayer;
import com.csdy.good_island_mob.mob.GoodIslandMob;
import com.csdy.good_island_mob.network.DeathSoundPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.PacketDistributor;

@Mod.EventBusSubscriber(modid = GoodIslandMobModMain.MODID)
public class DeathMusicHandler {

    @SubscribeEvent
    public static void onPlayerKilledByMob(LivingDeathEvent event) {
        if (!event.getEntity().level().isClientSide && event.getEntity() instanceof ServerPlayer player) {
            if (event.getSource().getEntity() instanceof GoodIslandMob) {
                GoodIslandMobModMain.CHANNEL.send(
                        PacketDistributor.PLAYER.with(() -> player),
                        new DeathSoundPacket()
                );
            }
        }
    }

}
