package net.hazen.outofthecloset.Items.Armor.FNAF.FreddyFazbear;

import net.hazen.outofthecloset.Items.OOTCUtils.OOTCGeckolibArmorItem;
import net.minecraft.world.item.ArmorMaterials;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public class FreddyFazbearArmorItem extends OOTCGeckolibArmorItem {
    public FreddyFazbearArmorItem(Type type, Properties settings) {
        super(ArmorMaterials.LEATHER, type, settings);
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public GeoArmorRenderer<?> supplyRenderer() {
        return new FreddyFazbearArmorRenderer(new FreddyFazbearArmorModel());
    }
}