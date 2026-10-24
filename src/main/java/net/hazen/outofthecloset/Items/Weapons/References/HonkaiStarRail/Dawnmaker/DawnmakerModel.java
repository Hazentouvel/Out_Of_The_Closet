package net.hazen.outofthecloset.Items.Weapons.References.HonkaiStarRail.Dawnmaker;

import net.hazen.outofthecloset.OutOfTheCloset;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.DefaultedItemGeoModel;

public class DawnmakerModel extends DefaultedItemGeoModel<DawnmakerItem> {
    public DawnmakerModel() {
        super(ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, ""));
    }

    @Override
    public ResourceLocation getModelResource(DawnmakerItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "geo/item/weapons/dawnmaker.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(DawnmakerItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "textures/item/weapons/dawnmaker.png");
    }

    @Override
    public ResourceLocation getAnimationResource(DawnmakerItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "animations/basic.animation.json");
    }
}
