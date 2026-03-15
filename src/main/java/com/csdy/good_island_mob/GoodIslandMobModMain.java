package com.csdy.good_island_mob;

import com.csdy.good_island_mob.mob.GoodIslandMob;
import com.csdy.good_island_mob.mob.render.GoodIslandMobRenderer;
import com.csdy.good_island_mob.network.DeathSoundPacket;
import com.csdy.good_island_mob.register.GoodIslandMobRegister;
import com.csdy.good_island_mob.register.ItemRegister;
import com.csdy.good_island_mob.tab.GoodIslandMobTab;
import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;
import org.slf4j.Logger;

import java.util.Map;

@SuppressWarnings("all")
@Mod(GoodIslandMobModMain.MODID)
@Mod.EventBusSubscriber(modid = GoodIslandMobModMain.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class GoodIslandMobModMain {
    public static final String MODID = "good_island_mob";
    private static final Logger LOGGER = LogUtils.getLogger();
    private static Map mobMap;


    //TODO:会飞的鲨鱼，自动生成的刷怪蛋和不同生物不同属性补正 被打死的时候欢呼一下
    //再做一个唱片

    public GoodIslandMobModMain() {
        LOGGER.info("GoodIslandMob initialized");
        final ModLoadingContext context = ModLoadingContext.get();
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        context.registerConfig(ModConfig.Type.COMMON, GoodIslandMobConfig.GOOD_ISLAND_MOB_CONFIG);
        MinecraftForge.EVENT_BUS.register(this);
        GoodIslandMobTab.CREATIVE_MODE_TABS.register(bus);
        GoodIslandMobRegister.GOOD_ISLAND_MOB_ENTITY_TYPE.register(bus);
        ItemRegister.ITEMS.register(bus);
        ItemRegister.HIDDEN.register(bus);
    }

    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(MODID, "main"),
            () -> "1",
            "1"::equals,
            "1"::equals
    );

    @SubscribeEvent
    public static void commonSetup(FMLCommonSetupEvent event) {
        // 使用 enqueueWork 确保线程安全
        event.enqueueWork(() -> {
            CHANNEL.registerMessage(0, DeathSoundPacket.class, DeathSoundPacket::encode, DeathSoundPacket::decode, DeathSoundPacket::handle);
            System.out.println("Good Island Mob: 通用设置已完成！");
        });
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