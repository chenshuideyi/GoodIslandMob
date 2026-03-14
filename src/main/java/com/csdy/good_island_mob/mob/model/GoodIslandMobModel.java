package com.csdy.good_island_mob.mob.model;

import com.csdy.good_island_mob.GoodIslandMobModMain;
import com.csdy.good_island_mob.mob.GoodIslandMob;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.ForgeRegistries;
import software.bernie.geckolib.model.GeoModel;

import java.util.Optional;

@SuppressWarnings("all")
public class GoodIslandMobModel<T extends GoodIslandMob> extends GeoModel<T> {
    // 自动根据注册名匹配生物动画/模型/纹理
    // 映射到 assets/good_island_mob/geo/foo.geo.json
    // 映射到 assets/good_island_mob/textures/entity/foo.png
    // 映射到 assets/good_island_mob/animations/foo.animation.json

    @Override
    public ResourceLocation getModelResource(T animatable) {
        ResourceLocation id = getEntityId(animatable);
        return new ResourceLocation(id.getNamespace(), "geo/" + id.getPath() + ".geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(T animatable) {
        ResourceLocation id = getEntityId(animatable);
        return new ResourceLocation(id.getNamespace(), "textures/entity/" + id.getPath() + ".png");
    }

    @Override
    public ResourceLocation getAnimationResource(T animatable) {
        ResourceLocation id = getEntityId(animatable);
        return new ResourceLocation(id.getNamespace(), "animations/" + id.getPath() + ".animation.json");
    }

    private ResourceLocation getEntityId(T animatable) {
        return Optional.ofNullable(ForgeRegistries.ENTITY_TYPES.getKey(animatable.getType()))
                .orElse(new ResourceLocation(GoodIslandMobModMain.MODID, "default_mob"));
    }

}
