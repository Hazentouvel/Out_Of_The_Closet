package net.hazen.outofthecloset.Items.Armor.FNAF.Fredbear;

import net.hazen.outofthecloset.OutOfTheCloset;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class FredbearArmorModel extends DefaultedEntityGeoModel<FredbearArmorItem> {
    public FredbearArmorModel() {
        super(ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, ""));
    }

    // Just replace where the path is with the file path of your texture, EZ PZ
    @Override
    public ResourceLocation getModelResource(FredbearArmorItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "geo/armor/freddy_fazbear_armor.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FredbearArmorItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "textures/armor/fredbear_armor.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FredbearArmorItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "animations/basic.animation.json");
    }
}
