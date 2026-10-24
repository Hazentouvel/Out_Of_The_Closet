package net.hazen.outofthecloset.Items.Armor.HertaPuppet;

import net.hazen.outofthecloset.OutOfTheCloset;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class HertaPuppetArmorModel extends DefaultedEntityGeoModel<HertaPuppetArmorItem> {
    public HertaPuppetArmorModel() {
        super(ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, ""));
    }

    // Just replace where the path is with the file path of your texture, EZ PZ
    @Override
    public ResourceLocation getModelResource(HertaPuppetArmorItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "geo/armor/herta_puppet_armor.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(HertaPuppetArmorItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "textures/armor/herta_puppet_armor.png");
    }

    @Override
    public ResourceLocation getAnimationResource(HertaPuppetArmorItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "animations/basic.animation.json");
    }
}
