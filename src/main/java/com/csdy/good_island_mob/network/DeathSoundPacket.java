package com.csdy.good_island_mob.network;

import com.csdy.good_island_mob.SoundPlayer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class DeathSoundPacket {
    public DeathSoundPacket() {}

    public static void encode(DeathSoundPacket msg, FriendlyByteBuf buffer) {}

    public static DeathSoundPacket decode(FriendlyByteBuf buffer) {
        return new DeathSoundPacket();
    }

    public static void handle(DeathSoundPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            SoundPlayer.tryPlay("people-people-performance-cheer1.wav", -10f);
        });
        ctx.get().setPacketHandled(true);
    }
}
