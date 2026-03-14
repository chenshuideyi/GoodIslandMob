package com.csdy.good_island_mob.mob.render;

import com.csdy.good_island_mob.mob.GoodIslandMob;
import com.csdy.good_island_mob.mob.model.GoodIslandMobModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;


public class GoodIslandMobRenderer<T extends GoodIslandMob> extends GeoEntityRenderer<T> {

    public GoodIslandMobRenderer(EntityRendererProvider.Context context) {
        super(context, new GoodIslandMobModel<>());
    }

}
