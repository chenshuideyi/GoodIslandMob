package com.csdy.good_island_mob;

import com.csdy.good_island_mob.mob.GoodIslandMob;
import com.csdy.good_island_mob.mob.render.GoodIslandMobRenderer;
import com.csdy.good_island_mob.register.GoodIslandMobRegister;
import com.csdy.good_island_mob.tab.GoodIslandMobTab;
import com.mojang.logging.LogUtils;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(GoodIslandMobModMain.MODID)
@Mod.EventBusSubscriber(modid = GoodIslandMobModMain.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class GoodIslandMobModMain {
    public static final String MODID = "good_island_mob";
    private static final Logger LOGGER = LogUtils.getLogger();

    public GoodIslandMobModMain() {
        LOGGER.info("GoodIslandMob initialized");
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        MinecraftForge.EVENT_BUS.register(this);
        GoodIslandMobTab.CREATIVE_MODE_TABS.register(bus);
        GoodIslandMobRegister.GOOD_ISLAND_MOB_ENTITY_TYPE.register(bus);
    }

    @SubscribeEvent
    public static void registerRenderers(final EntityRenderersEvent.RegisterRenderers event) {
        GoodIslandMobRegister.GOOD_ISLAND_MOB_ENTITY_TYPE.getEntries().forEach(registryObject -> {
            event.registerEntityRenderer(
                    (EntityType<? extends GoodIslandMob>) registryObject.get(),
                    GoodIslandMobRenderer::new
            );
        });
    }

    @SubscribeEvent
    public static void addAttribute(EntityAttributeCreationEvent event) {
        GoodIslandMobRegister.GOOD_ISLAND_MOB_ENTITY_TYPE.getEntries().forEach(registryObject -> {
            AttributeSupplier attributes = GoodIslandMob.createAttributes().build();
            event.put((EntityType<? extends GoodIslandMob>) registryObject.get(), attributes);
        });
    }


}