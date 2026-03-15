package com.csdy.good_island_mob.tab;

import com.csdy.good_island_mob.register.ItemRegister;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import static com.csdy.good_island_mob.GoodIslandMobModMain.MODID;

public class GoodIslandMobTab {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final RegistryObject<CreativeModeTab> TAB = CREATIVE_MODE_TABS.register(MODID, () -> CreativeModeTab.builder()
            .title(Component.translatable("good_island_mob_tab"))
            .withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
            .icon(() -> new ItemStack(ItemRegister.LOGO.get()))
            .displayItems((enabledFeatures, output) -> {
                for(RegistryObject<Item> item : ItemRegister.ITEMS.getEntries()){
                    output.accept(item.get());
                }
            })
            .build());
}
