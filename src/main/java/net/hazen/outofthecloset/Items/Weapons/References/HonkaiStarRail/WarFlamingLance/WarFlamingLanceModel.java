package net.hazen.outofthecloset.Items.Weapons.References.HonkaiStarRail.WarFlamingLance;

import net.hazen.outofthecloset.OutOfTheCloset;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.DefaultedItemGeoModel;

public class WarFlamingLanceModel extends DefaultedItemGeoModel<WarFlamingLanceItem> {
    public WarFlamingLanceModel() {
        super(ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, ""));
    }

    @Override
    public ResourceLocation getModelResource(WarFlamingLanceItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "geo/item/weapons/war_flaming_lance.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(WarFlamingLanceItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "textures/item/weapons/war_flaming_lance.png");
    }

    @Override
    public ResourceLocation getAnimationResource(WarFlamingLanceItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "animations/basic.animation.json");
    }
}
