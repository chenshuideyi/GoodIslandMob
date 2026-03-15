package com.csdy.good_island_mob.register;

import com.csdy.good_island_mob.item.Radio;
import net.minecraft.world.item.EmptyMapItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import static com.csdy.good_island_mob.GoodIslandMobModMain.MODID;

public class ItemRegister {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    public static final DeferredRegister<Item> HIDDEN = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);

    public static final RegistryObject<Item> RADIO = ITEMS.register("radio", Radio::new);
    public static final RegistryObject<Item> LOGO = HIDDEN.register("logo_item",
            () -> new EmptyMapItem(new Item.Properties()
                    .stacksTo(1)
                    .rarity(Rarity.COMMON)
            ));

}
