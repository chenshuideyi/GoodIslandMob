package com.csdy.good_island_mob.mob.model;

import com.csdy.good_island_mob.GoodIslandMobModMain;
import com.csdy.good_island_mob.mob.GoodIslandMob;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.ForgeRegistries;
import software.bernie.geckolib.model.GeoModel;

import java.util.Optional;

import static com.csdy.good_island_mob.GoodIslandMobConfig.HQ_MODE;

@SuppressWarnings("all")
public class GoodIslandMobModel<T extends GoodIslandMob> extends GeoModel<T> {
    // 自动根据注册名匹配生物动画/模型/纹理
    // 映射到 assets/good_island_mob/geo/foo.geo.json
    // 映射到 assets/good_island_mob/textures/entity/foo.png
    // 映射到 assets/good_island_mob/animations/foo.animation.json
    // 配置文件映射到hq

    @Override
    public ResourceLocation getModelResource(T animatable) {
        return getResource(animatable, "geo/", ".geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(T animatable) {
        return getResource(animatable, "textures/entity/", ".png");
    }

    @Override
    public ResourceLocation getAnimationResource(T animatable) {
        return getResource(animatable, "animations/", ".animation.json");
    }

    /**
     * 通用资源获取逻辑
     * @param prefix 路径前缀，如 "geo/"
     * @param suffix 文件后缀，如 ".geo.json"
     */
    private ResourceLocation getResource(T animatable, String prefix, String suffix) {
        ResourceLocation id = getEntityId(animatable);
        String path = id.getPath();

        if (HQ_MODE.get()) {
            path = path + "_hq";
        }

        return new ResourceLocation(id.getNamespace(), prefix + path + suffix);
    }

    private ResourceLocation getEntityId(T animatable) {
        return Optional.ofNullable(ForgeRegistries.ENTITY_TYPES.getKey(animatable.getType()))
                .orElse(new ResourceLocation(GoodIslandMobModMain.MODID, "default_mob"));
    }

}
