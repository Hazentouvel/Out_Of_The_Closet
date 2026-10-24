package net.hazen.outofthecloset.Items.Armor.FNAF.Fredbear;

import net.hazen.outofthecloset.Items.OOTCUtils.OOTCGeckolibArmorItem;
import net.minecraft.world.item.ArmorMaterials;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public class FredbearArmorItem extends OOTCGeckolibArmorItem {
    public FredbearArmorItem(Type type, Properties settings) {
        super(ArmorMaterials.LEATHER, type, settings);
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public GeoArmorRenderer<?> supplyRenderer() {
        return new FredbearArmorRenderer(new FredbearArmorModel());
    }
}