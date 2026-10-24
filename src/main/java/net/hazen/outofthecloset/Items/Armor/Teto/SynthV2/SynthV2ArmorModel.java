package net.hazen.outofthecloset.Items.Armor.Teto.SynthV2;

import net.hazen.outofthecloset.OutOfTheCloset;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class SynthV2ArmorModel extends DefaultedEntityGeoModel<SynthV2ArmorItem> {
    public SynthV2ArmorModel() {
        super(ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, ""));
    }

    // Just replace where the path is with the file path of your texture, EZ PZ
    @Override
    public ResourceLocation getModelResource(SynthV2ArmorItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "geo/armor/synthv2_armor.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(SynthV2ArmorItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "textures/armor/synthv2_armor.png");
    }

    @Override
    public ResourceLocation getAnimationResource(SynthV2ArmorItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "animations/basic.animation.json");
    }
}
