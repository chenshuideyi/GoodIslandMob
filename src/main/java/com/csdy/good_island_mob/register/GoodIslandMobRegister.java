package com.csdy.good_island_mob.register;


import com.csdy.good_island_mob.GoodIslandMobModMain;
import com.csdy.good_island_mob.mob.GoodIslandMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.Level;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, modid = GoodIslandMobModMain.MODID)
public class GoodIslandMobRegister {

    public static final DeferredRegister<EntityType<?>> GOOD_ISLAND_MOB_ENTITY_TYPE = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, GoodIslandMobModMain.MODID);

    public GoodIslandMobRegister(IEventBus modBus) {
        GOOD_ISLAND_MOB_ENTITY_TYPE.register(modBus);
    }

    public static final RegistryObject<EntityType<GoodIslandMob>> GORILLA =
            GOOD_ISLAND_MOB_ENTITY_TYPE.register("gorilla",
                    () -> EntityType.Builder.of(
                                    (EntityType<GoodIslandMob> type, Level level) ->
                                            new GoodIslandMob(type, level, true),
                                    MobCategory.MONSTER)
                            .sized(1.5f, 1.5f)
                            .clientTrackingRange(14)
                            .build(GoodIslandMobModMain.MODID+"gorilla"));


}
