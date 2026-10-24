package net.hazen.outofthecloset.Items.OOTCUtils;

import net.hazen.outofthecloset.Items.Weapons.References.HonkaiStarRail.WarFlamingLance.WarFlamingLanceItem;
import net.hazen.outofthecloset.Items.Weapons.References.HonkaiStarRail.WarFlamingLance.WarFlamingLanceRenderer;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.*;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.function.Consumer;

public class OOTCGeckolibSwordItem extends SwordItem implements GeoItem {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public OOTCGeckolibSwordItem(Tier tier, Properties properties) {
        super(tier, properties);
    }

    // Geckolib
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<OOTCGeckolibSwordItem>(this, "controller", this::predicate));
    }

    private PlayState predicate(AnimationState<OOTCGeckolibSwordItem> itemAnimationState)
    {
        itemAnimationState.getController().setAnimation(RawAnimation.begin().thenLoop("idle"));
        return PlayState.CONTINUE;
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
