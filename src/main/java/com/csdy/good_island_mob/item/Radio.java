package com.csdy.good_island_mob.item;

import com.csdy.good_island_mob.SoundPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class Radio extends Item {

    public Radio() {
        super((new Item.Properties()).stacksTo(1).rarity(Rarity.EPIC));
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        InteractionResultHolder<ItemStack> use = super.use(level, player, hand);
        if (level.isClientSide) {
            SoundPlayer.tryPlay("Jazz_Me_Blues.wav",-10f);
        }
        return use;
    }


}
