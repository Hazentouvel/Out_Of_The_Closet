package net.hazen.outofthecloset.Items.Armor.Teto.Utau;

import net.hazen.outofthecloset.Items.OOTCUtils.OOTCGeckolibArmorItem;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ArmorMaterials;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

import java.util.List;

public class UtauArmorItem extends OOTCGeckolibArmorItem {
    public UtauArmorItem(Type type, Properties settings) {
        super(ArmorMaterials.LEATHER, type, settings);
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public GeoArmorRenderer<?> supplyRenderer() {
        return new UtauArmorRenderer(new UtauArmorModel());
    }
}