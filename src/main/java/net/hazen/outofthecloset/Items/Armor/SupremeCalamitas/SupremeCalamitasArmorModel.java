package net.hazen.outofthecloset.Items.Armor.SupremeCalamitas;

import net.hazen.outofthecloset.OutOfTheCloset;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class SupremeCalamitasArmorModel extends DefaultedEntityGeoModel<SupremeCalamitasArmorItem> {
    public SupremeCalamitasArmorModel() {
        super(ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, ""));
    }

    // Just replace where the path is with the file path of your texture, EZ PZ
    @Override
    public ResourceLocation getModelResource(SupremeCalamitasArmorItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "geo/armor/supreme_calamitas_armor.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(SupremeCalamitasArmorItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "textures/armor/supreme_calamitas_armor.png");
    }

    @Override
    public ResourceLocation getAnimationResource(SupremeCalamitasArmorItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "animations/basic.animation.json");
    }
}
