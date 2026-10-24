package net.hazen.outofthecloset.Datagen.Tags;

import net.hazen.outofthecloset.OutOfTheCloset;
import net.hazen.outofthecloset.Registries.OOTCItemRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class OOTCItemTagProvider extends ItemTagsProvider {
    public OOTCItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, OutOfTheCloset.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {

        /*
        *** Armor Tags
         */

        tag(ItemTags.DURABILITY_ENCHANTABLE)
                .add(OOTCItemRegistry.DAWNMAKER.get())
                .add(OOTCItemRegistry.WAR_FLAMING_LANCE.get())


                // Helmets
                .add(OOTCItemRegistry.FRIEREN_HELMET.get())
                .add(OOTCItemRegistry.GIORNO_GIOVANNA_HELMET.get())
                .add(OOTCItemRegistry.FREDDY_FAZBEAR_HELMET.get())
                .add(OOTCItemRegistry.FREDBEAR_HELMET.get())
                .add(OOTCItemRegistry.HERTA_PUPPET_HELMET.get())
                .add(OOTCItemRegistry.PROJECT_SEKAI_HELMET.get())
                .add(OOTCItemRegistry.ROTTEN_GIRL_HELMET.get())
                .add(OOTCItemRegistry.NERU_HELMET.get())
                .add(OOTCItemRegistry.SYNTHV2_HELMET.get())
                .add(OOTCItemRegistry.UTAU_HELMET.get())


                // Chestplates
                .add(OOTCItemRegistry.FRIEREN_CHESTPLATE.get())
                .add(OOTCItemRegistry.GIORNO_GIOVANNA_CHESTPLATE.get())
                .add(OOTCItemRegistry.FREDDY_FAZBEAR_CHESTPLATE.get())
                .add(OOTCItemRegistry.FREDBEAR_CHESTPLATE.get())
                .add(OOTCItemRegistry.HERTA_PUPPET_CHESTPLATE.get())
                .add(OOTCItemRegistry.PROJECT_SEKAI_CHESTPLATE.get())
                .add(OOTCItemRegistry.ROTTEN_GIRL_CHESTPLATE.get())
                .add(OOTCItemRegistry.NERU_CHESTPLATE.get())
                .add(OOTCItemRegistry.SYNTHV2_CHESTPLATE.get())
                .add(OOTCItemRegistry.UTAU_CHESTPLATE.get())

                // Leggings
                .add(OOTCItemRegistry.FRIEREN_LEGGINGS.get())
                .add(OOTCItemRegistry.GIORNO_GIOVANNA_LEGGINGS.get())
                .add(OOTCItemRegistry.FREDDY_FAZBEAR_LEGGINGS.get())
                .add(OOTCItemRegistry.FREDBEAR_LEGGINGS.get())
                .add(OOTCItemRegistry.HERTA_PUPPET_LEGGINGS.get())
                .add(OOTCItemRegistry.PROJECT_SEKAI_LEGGINGS.get())
                .add(OOTCItemRegistry.ROTTEN_GIRL_LEGGINGS.get())
                .add(OOTCItemRegistry.NERU_LEGGINGS.get())
                .add(OOTCItemRegistry.SYNTHV2_LEGGINGS.get())
                .add(OOTCItemRegistry.UTAU_LEGGINGS.get())

                // Boots
                .add(OOTCItemRegistry.FRIEREN_BOOTS.get())
                .add(OOTCItemRegistry.GIORNO_GIOVANNA_BOOTS.get())
                .add(OOTCItemRegistry.FREDDY_FAZBEAR_BOOTS.get())
                .add(OOTCItemRegistry.FREDBEAR_BOOTS.get())
                .add(OOTCItemRegistry.HERTA_PUPPET_BOOTS.get())
                .add(OOTCItemRegistry.PROJECT_SEKAI_BOOTS.get())
                .add(OOTCItemRegistry.ROTTEN_GIRL_BOOTS.get())
                .add(OOTCItemRegistry.NERU_BOOTS.get())
                .add(OOTCItemRegistry.SYNTHV2_BOOTS.get())
                .add(OOTCItemRegistry.UTAU_BOOTS.get())
        ;

        tag(ItemTags.HEAD_ARMOR)
                .add(OOTCItemRegistry.FRIEREN_HELMET.get())
                .add(OOTCItemRegistry.GIORNO_GIOVANNA_HELMET.get())
                .add(OOTCItemRegistry.FREDDY_FAZBEAR_HELMET.get())
                .add(OOTCItemRegistry.FREDBEAR_HELMET.get())
                .add(OOTCItemRegistry.HERTA_PUPPET_HELMET.get())
                .add(OOTCItemRegistry.PROJECT_SEKAI_HELMET.get())
                .add(OOTCItemRegistry.ROTTEN_GIRL_HELMET.get())
                .add(OOTCItemRegistry.NERU_HELMET.get())
                .add(OOTCItemRegistry.SYNTHV2_HELMET.get())
                .add(OOTCItemRegistry.UTAU_HELMET.get())
        ;

        tag(ItemTags.HEAD_ARMOR_ENCHANTABLE)
                .add(OOTCItemRegistry.FRIEREN_HELMET.get())
                .add(OOTCItemRegistry.GIORNO_GIOVANNA_HELMET.get())
                .add(OOTCItemRegistry.FREDDY_FAZBEAR_HELMET.get())
                .add(OOTCItemRegistry.FREDBEAR_HELMET.get())
                .add(OOTCItemRegistry.HERTA_PUPPET_HELMET.get())
                .add(OOTCItemRegistry.PROJECT_SEKAI_HELMET.get())
                .add(OOTCItemRegistry.ROTTEN_GIRL_HELMET.get())
                .add(OOTCItemRegistry.NERU_HELMET.get())
                .add(OOTCItemRegistry.SYNTHV2_HELMET.get())
                .add(OOTCItemRegistry.UTAU_HELMET.get())
        ;

        tag(ItemTags.CHEST_ARMOR)
                .add(OOTCItemRegistry.FRIEREN_CHESTPLATE.get())
                .add(OOTCItemRegistry.GIORNO_GIOVANNA_CHESTPLATE.get())
                .add(OOTCItemRegistry.FREDDY_FAZBEAR_CHESTPLATE.get())
                .add(OOTCItemRegistry.FREDBEAR_CHESTPLATE.get())
                .add(OOTCItemRegistry.HERTA_PUPPET_CHESTPLATE.get())
                .add(OOTCItemRegistry.PROJECT_SEKAI_CHESTPLATE.get())
                .add(OOTCItemRegistry.ROTTEN_GIRL_CHESTPLATE.get())
                .add(OOTCItemRegistry.NERU_CHESTPLATE.get())
                .add(OOTCItemRegistry.SYNTHV2_CHESTPLATE.get())
                .add(OOTCItemRegistry.UTAU_CHESTPLATE.get())
        ;

        tag(ItemTags.CHEST_ARMOR_ENCHANTABLE)
                .add(OOTCItemRegistry.FRIEREN_CHESTPLATE.get())
                .add(OOTCItemRegistry.GIORNO_GIOVANNA_CHESTPLATE.get())
                .add(OOTCItemRegistry.FREDDY_FAZBEAR_CHESTPLATE.get())
                .add(OOTCItemRegistry.FREDBEAR_CHESTPLATE.get())
                .add(OOTCItemRegistry.HERTA_PUPPET_CHESTPLATE.get())
                .add(OOTCItemRegistry.PROJECT_SEKAI_CHESTPLATE.get())
                .add(OOTCItemRegistry.ROTTEN_GIRL_CHESTPLATE.get())
                .add(OOTCItemRegistry.NERU_CHESTPLATE.get())
                .add(OOTCItemRegistry.SYNTHV2_CHESTPLATE.get())
                .add(OOTCItemRegistry.UTAU_CHESTPLATE.get())
        ;

        tag(ItemTags.LEG_ARMOR)
                .add(OOTCItemRegistry.FRIEREN_LEGGINGS.get())
                .add(OOTCItemRegistry.GIORNO_GIOVANNA_LEGGINGS.get())
                .add(OOTCItemRegistry.FREDDY_FAZBEAR_LEGGINGS.get())
                .add(OOTCItemRegistry.FREDBEAR_LEGGINGS.get())
                .add(OOTCItemRegistry.HERTA_PUPPET_LEGGINGS.get())
                .add(OOTCItemRegistry.PROJECT_SEKAI_LEGGINGS.get())
                .add(OOTCItemRegistry.ROTTEN_GIRL_LEGGINGS.get())
                .add(OOTCItemRegistry.NERU_LEGGINGS.get())
                .add(OOTCItemRegistry.SYNTHV2_LEGGINGS.get())
                .add(OOTCItemRegistry.UTAU_LEGGINGS.get())
        ;

        tag(ItemTags.LEG_ARMOR_ENCHANTABLE)
                .add(OOTCItemRegistry.FRIEREN_LEGGINGS.get())
                .add(OOTCItemRegistry.GIORNO_GIOVANNA_LEGGINGS.get())
                .add(OOTCItemRegistry.FREDDY_FAZBEAR_LEGGINGS.get())
                .add(OOTCItemRegistry.FREDBEAR_LEGGINGS.get())
                .add(OOTCItemRegistry.HERTA_PUPPET_LEGGINGS.get())
                .add(OOTCItemRegistry.PROJECT_SEKAI_LEGGINGS.get())
                .add(OOTCItemRegistry.ROTTEN_GIRL_LEGGINGS.get())
                .add(OOTCItemRegistry.NERU_LEGGINGS.get())
                .add(OOTCItemRegistry.SYNTHV2_LEGGINGS.get())
                .add(OOTCItemRegistry.UTAU_LEGGINGS.get())
        ;

        tag(ItemTags.FOOT_ARMOR)
                .add(OOTCItemRegistry.FRIEREN_BOOTS.get())
                .add(OOTCItemRegistry.GIORNO_GIOVANNA_BOOTS.get())
                .add(OOTCItemRegistry.FREDDY_FAZBEAR_BOOTS.get())
                .add(OOTCItemRegistry.FREDBEAR_BOOTS.get())
                .add(OOTCItemRegistry.HERTA_PUPPET_BOOTS.get())
                .add(OOTCItemRegistry.PROJECT_SEKAI_BOOTS.get())
                .add(OOTCItemRegistry.ROTTEN_GIRL_BOOTS.get())
                .add(OOTCItemRegistry.NERU_BOOTS.get())
                .add(OOTCItemRegistry.SYNTHV2_BOOTS.get())
                .add(OOTCItemRegistry.UTAU_BOOTS.get())
        ;

        tag(ItemTags.FOOT_ARMOR_ENCHANTABLE)
                .add(OOTCItemRegistry.FRIEREN_BOOTS.get())
                .add(OOTCItemRegistry.GIORNO_GIOVANNA_BOOTS.get())
                .add(OOTCItemRegistry.FREDDY_FAZBEAR_BOOTS.get())
                .add(OOTCItemRegistry.FREDBEAR_BOOTS.get())
                .add(OOTCItemRegistry.HERTA_PUPPET_BOOTS.get())
                .add(OOTCItemRegistry.PROJECT_SEKAI_BOOTS.get())
                .add(OOTCItemRegistry.ROTTEN_GIRL_BOOTS.get())
                .add(OOTCItemRegistry.NERU_BOOTS.get())
                .add(OOTCItemRegistry.SYNTHV2_BOOTS.get())
                .add(OOTCItemRegistry.UTAU_BOOTS.get())
        ;

        /*
        *** Tools and Weapons Tags
         */

//        tag(ItemTags.AXES)
//
//        ;

        tag(ItemTags.SHARP_WEAPON_ENCHANTABLE)
                .add(OOTCItemRegistry.DAWNMAKER.get())
                .add(OOTCItemRegistry.WAR_FLAMING_LANCE.get())
        ;

        tag(ItemTags.SWORDS)
                .add(OOTCItemRegistry.DAWNMAKER.get())
                .add(OOTCItemRegistry.WAR_FLAMING_LANCE.get())
        ;

//        tag(Tags.Items.TOOLS_MACE)
//
//        ;

//        tag(ItemTags.MACE_ENCHANTABLE)
//
//        ;

    }
}