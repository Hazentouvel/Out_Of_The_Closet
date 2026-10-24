package net.hazen.outofthecloset.Items.Weapons.References.HonkaiStarRail.Dawnmaker;

import net.hazen.outofthecloset.Items.OOTCUtils.OOTCGeckolibSwordItem;
import net.minecraft.ChatFormatting;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import org.jetbrains.annotations.NotNull;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.*;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.List;
import java.util.function.Consumer;

public class DawnmakerItem extends OOTCGeckolibSwordItem {

    public DawnmakerItem() {
        super(Tiers.IRON,
                (new Item.Properties())
                        .attributes(SwordItem.createAttributes(Tiers.IRON,
                                3,
                                -2.4F))
        );
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @NotNull TooltipContext context, @NotNull List<Component> lines, @NotNull TooltipFlag flag) {
        super.appendHoverText(stack, context, lines, flag);

        // Custom item description section
        lines.add(Component.translatable("item.outofthecloset.honkai_star_rail.description")
                .withStyle(ChatFormatting.WHITE, ChatFormatting.ITALIC));
    }

    // Your renderer for items
    @Override
    public void createGeoRenderer(Consumer<GeoRenderProvider> consumer) {
        consumer.accept(new GeoRenderProvider() {
            private DawnmakerRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getGeoItemRenderer() {
                if (this.renderer == null)
                    this.renderer = new DawnmakerRenderer();

                return this.renderer;
            }
        });
    }

}
