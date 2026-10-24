package net.hazen.outofthecloset.Registries;

import net.hazen.outofthecloset.OutOfTheCloset;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class OOTCCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, OutOfTheCloset.MOD_ID);

    public static final Supplier<CreativeModeTab> OUT_OF_THE_CLOSET_COSMETICS = CREATIVE_MODE_TAB.register("outofthecloset_cosmetics",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(OOTCItemRegistry.FRIEREN_HELMET.get()))
                    .title(Component.translatable("creativetab.outofthecloset.outofthecloset_cosmetics"))
                    .displayItems((itemDisplayParameters, output) -> {

                        output.accept(OOTCItemRegistry.SPOOL_EMPTY.get());

                        output.accept(OOTCItemRegistry.SPOOL_WAR_FLAMING_LANCE.get());
                        output.accept(OOTCItemRegistry.SPOOL_DAWNMAKER.get());

                        output.accept(OOTCItemRegistry.SPOOL_FRIEREN.get());
                        output.accept(OOTCItemRegistry.SPOOL_GIORNO_GIOVANNA.get());
                        output.accept(OOTCItemRegistry.SPOOL_FREDDY_FAZBEAR.get());
                        output.accept(OOTCItemRegistry.SPOOL_FREDBEAR.get());
                        output.accept(OOTCItemRegistry.SPOOL_HERTA_PUPPET.get());
                        output.accept(OOTCItemRegistry.SPOOL_PROJECT_SEKAI.get());
                        output.accept(OOTCItemRegistry.SPOOL_ROTTEN_GIRL.get());
                        output.accept(OOTCItemRegistry.SPOOL_NERU.get());
                        output.accept(OOTCItemRegistry.SPOOL_SUPREME_CALAMITAS.get());
                        output.accept(OOTCItemRegistry.SPOOL_SYNTHV2.get());
                        output.accept(OOTCItemRegistry.SPOOL_UTAU.get());

                        output.accept(OOTCItemRegistry.DAWNMAKER.get());
                        output.accept(OOTCItemRegistry.WAR_FLAMING_LANCE.get());

                        output.accept(OOTCItemRegistry.FRIEREN_HELMET.get());
                        output.accept(OOTCItemRegistry.FRIEREN_CHESTPLATE.get());
                        output.accept(OOTCItemRegistry.FRIEREN_LEGGINGS.get());
                        output.accept(OOTCItemRegistry.FRIEREN_BOOTS.get());

                        output.accept(OOTCItemRegistry.GIORNO_GIOVANNA_HELMET.get());
                        output.accept(OOTCItemRegistry.GIORNO_GIOVANNA_CHESTPLATE.get());
                        output.accept(OOTCItemRegistry.GIORNO_GIOVANNA_LEGGINGS.get());
                        output.accept(OOTCItemRegistry.GIORNO_GIOVANNA_BOOTS.get());

                        output.accept(OOTCItemRegistry.FREDDY_FAZBEAR_HELMET.get());
                        output.accept(OOTCItemRegistry.FREDDY_FAZBEAR_CHESTPLATE.get());
                        output.accept(OOTCItemRegistry.FREDDY_FAZBEAR_LEGGINGS.get());
                        output.accept(OOTCItemRegistry.FREDDY_FAZBEAR_BOOTS.get());

                        output.accept(OOTCItemRegistry.FREDBEAR_HELMET.get());
                        output.accept(OOTCItemRegistry.FREDBEAR_CHESTPLATE.get());
                        output.accept(OOTCItemRegistry.FREDBEAR_LEGGINGS.get());
                        output.accept(OOTCItemRegistry.FREDBEAR_BOOTS.get());

                        output.accept(OOTCItemRegistry.HERTA_PUPPET_HELMET.get());
                        output.accept(OOTCItemRegistry.HERTA_PUPPET_CHESTPLATE.get());
                        output.accept(OOTCItemRegistry.HERTA_PUPPET_LEGGINGS.get());
                        output.accept(OOTCItemRegistry.HERTA_PUPPET_BOOTS.get());

                        output.accept(OOTCItemRegistry.PROJECT_SEKAI_HELMET.get());
                        output.accept(OOTCItemRegistry.PROJECT_SEKAI_CHESTPLATE.get());
                        output.accept(OOTCItemRegistry.PROJECT_SEKAI_LEGGINGS.get());
                        output.accept(OOTCItemRegistry.PROJECT_SEKAI_BOOTS.get());

                        output.accept(OOTCItemRegistry.ROTTEN_GIRL_HELMET.get());
                        output.accept(OOTCItemRegistry.ROTTEN_GIRL_CHESTPLATE.get());
                        output.accept(OOTCItemRegistry.ROTTEN_GIRL_LEGGINGS.get());
                        output.accept(OOTCItemRegistry.ROTTEN_GIRL_BOOTS.get());

                        output.accept(OOTCItemRegistry.NERU_HELMET.get());
                        output.accept(OOTCItemRegistry.NERU_CHESTPLATE.get());
                        output.accept(OOTCItemRegistry.NERU_LEGGINGS.get());
                        output.accept(OOTCItemRegistry.NERU_BOOTS.get());

                        output.accept(OOTCItemRegistry.SUPREME_CALAMITAS_HELMET.get());
                        output.accept(OOTCItemRegistry.SUPREME_CALAMITAS_CHESTPLATE.get());
                        output.accept(OOTCItemRegistry.SUPREME_CALAMITAS_LEGGINGS.get());
                        output.accept(OOTCItemRegistry.SUPREME_CALAMITAS_BOOTS.get());

                        output.accept(OOTCItemRegistry.SYNTHV2_HELMET.get());
                        output.accept(OOTCItemRegistry.SYNTHV2_CHESTPLATE.get());
                        output.accept(OOTCItemRegistry.SYNTHV2_LEGGINGS.get());
                        output.accept(OOTCItemRegistry.SYNTHV2_BOOTS.get());

                        output.accept(OOTCItemRegistry.UTAU_HELMET.get());
                        output.accept(OOTCItemRegistry.UTAU_CHESTPLATE.get());
                        output.accept(OOTCItemRegistry.UTAU_LEGGINGS.get());
                        output.accept(OOTCItemRegistry.UTAU_BOOTS.get());

                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }

}