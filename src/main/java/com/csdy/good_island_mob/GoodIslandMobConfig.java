package com.csdy.good_island_mob;

import net.minecraftforge.common.ForgeConfigSpec;

public class GoodIslandMobConfig {

    public static final ForgeConfigSpec.Builder CONFIG = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.BooleanValue HQ_MODE = CONFIG.comment("使用高质量建模", "Use HQ Mob Model").define("hq_mode", false);

    public static final ForgeConfigSpec GOOD_ISLAND_MOB_CONFIG = CONFIG.build();

}
