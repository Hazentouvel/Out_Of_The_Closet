package net.hazen.outofthecloset.Items.Armor.SupremeCalamitas;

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

public class SupremeCalamitasArmorItem extends OOTCGeckolibArmorItem {
    public SupremeCalamitasArmorItem(Type type, Properties settings) {
        super(ArmorMaterials.LEATHER, type, settings);
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @NotNull Item.TooltipContext context, @NotNull List<Component> lines, @NotNull TooltipFlag flag) {
        super.appendHoverText(stack, context, lines, flag);

        // --- Custom item description section ---
        lines.add(Component.translatable("item.outofthecloset.calamity.description")
                .withStyle(ChatFormatting.WHITE, ChatFormatting.ITALIC));
    }
    @Override
    @OnlyIn(Dist.CLIENT)
    public GeoArmorRenderer<?> supplyRenderer() {
        return new SupremeCalamitasArmorRenderer(new SupremeCalamitasArmorModel());
    }
}