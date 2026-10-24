package net.hazen.outofthecloset.Items.Armor.FNAF.FreddyFazbear;

import net.hazen.outofthecloset.OutOfTheCloset;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class FreddyFazbearArmorModel extends DefaultedEntityGeoModel<FreddyFazbearArmorItem> {
    public FreddyFazbearArmorModel() {
        super(ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, ""));
    }

    // Just replace where the path is with the file path of your texture, EZ PZ
    @Override
    public ResourceLocation getModelResource(FreddyFazbearArmorItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "geo/armor/freddy_fazbear_armor.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FreddyFazbearArmorItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "textures/armor/freddy_fazbear_armor.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FreddyFazbearArmorItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "animations/basic.animation.json");
    }
}
