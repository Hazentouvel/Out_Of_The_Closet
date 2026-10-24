package net.hazen.outofthecloset.Datagen;

import net.hazen.outofthecloset.OutOfTheCloset;
import net.hazen.outofthecloset.Registries.OOTCItemRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;
import java.util.concurrent.CompletableFuture;

public class OOTCRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public OOTCRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {

        /*
        *** Spools
         */

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, OOTCItemRegistry.SPOOL_EMPTY.get(), 2)
                .pattern(" I ")
                .pattern(" I ")
                .pattern(" I ")
                .define('I', Items.IRON_NUGGET)
                .unlockedBy("has_iron_nugget", has(Items.IRON_NUGGET))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "crafting/spools/spool_empty"));


        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, OOTCItemRegistry.SPOOL_DAWNMAKER.get())
                .pattern("   ")
                .pattern("GSG")
                .pattern("   ")
                .define('S', OOTCItemRegistry.SPOOL_EMPTY.get())
                .define('G', Items.GOLD_INGOT)
                .unlockedBy("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "crafting/spools/spool_dawnmaker"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, OOTCItemRegistry.SPOOL_WAR_FLAMING_LANCE.get())
                .pattern(" B ")
                .pattern(" S ")
                .pattern(" P ")
                .define('S', OOTCItemRegistry.SPOOL_EMPTY.get())
                .define('B', Items.BLAZE_ROD)
                .define('P', Items.BLAZE_POWDER)
                .unlockedBy("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "crafting/spools/spool_war_flaming_lance"));


        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, OOTCItemRegistry.SPOOL_FRIEREN.get(), 4)
                .pattern(" G ")
                .pattern("WSW")
                .pattern(" G ")
                .define('S', OOTCItemRegistry.SPOOL_EMPTY.get())
                .define('G', Items.GOLD_INGOT)
                .define('W', Items.WHITE_DYE)
                .unlockedBy("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "crafting/spools/spool_frieren"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, OOTCItemRegistry.SPOOL_GIORNO_GIOVANNA.get(), 4)
                .pattern("GGG")
                .pattern(" S ")
                .pattern(" P ")
                .define('S', OOTCItemRegistry.SPOOL_EMPTY.get())
                .define('G', Items.GOLD_INGOT)
                .define('P', Items.PURPLE_DYE)
                .unlockedBy("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "crafting/spools/spool_giorno_giovanna"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, OOTCItemRegistry.SPOOL_FREDDY_FAZBEAR.get(), 4)
                .pattern("BDB")
                .pattern(" S ")
                .pattern(" B ")
                .define('S', OOTCItemRegistry.SPOOL_EMPTY.get())
                .define('B', Items.BROWN_DYE)
                .define('D', Items.BLACK_DYE)
                .unlockedBy("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "crafting/spools/spool_freddy_fazbear"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, OOTCItemRegistry.SPOOL_FREDBEAR.get())
                .pattern(" P ")
                .pattern(" S ")
                .pattern(" G ")
                .define('S', OOTCItemRegistry.SPOOL_FREDDY_FAZBEAR.get())
                .define('G', Items.GOLD_INGOT)
                .define('P', Items.PURPLE_DYE)
                .unlockedBy("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "crafting/spools/spool_fredbear"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, OOTCItemRegistry.SPOOL_HERTA_PUPPET.get(), 4)
                .pattern("   ")
                .pattern("ISI")
                .pattern("   ")
                .define('S', OOTCItemRegistry.SPOOL_EMPTY.get())
                .define('I', Items.ICE)
                .unlockedBy("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "crafting/spools/spool_herta_puppet"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, OOTCItemRegistry.SPOOL_PROJECT_SEKAI.get(), 4)
                .pattern("   ")
                .pattern("CSC")
                .pattern("C C")
                .define('S', OOTCItemRegistry.SPOOL_EMPTY.get())
                .define('C', Items.CYAN_DYE)
                .unlockedBy("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "crafting/spools/spool_project_sekai"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, OOTCItemRegistry.SPOOL_NERU.get())
                .pattern("   ")
                .pattern(" SY")
                .pattern("  Y")
                .define('S', OOTCItemRegistry.SPOOL_PROJECT_SEKAI.get())
                .define('Y', Items.YELLOW_DYE)
                .unlockedBy("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "crafting/spools/spool_neru"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, OOTCItemRegistry.SPOOL_UTAU.get(), 4)
                .pattern("   ")
                .pattern("RSR")
                .pattern("   ")
                .define('S', OOTCItemRegistry.SPOOL_EMPTY.get())
                .define('R', Items.RED_DYE)
                .unlockedBy("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "crafting/spools/spool_utau"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, OOTCItemRegistry.SPOOL_SYNTHV2.get())
                .pattern("   ")
                .pattern("RSR")
                .pattern("   ")
                .define('S', OOTCItemRegistry.SPOOL_UTAU.get())
                .define('R', Items.RED_DYE)
                .unlockedBy("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "crafting/spools/spool_synthv2"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, OOTCItemRegistry.SPOOL_SUPREME_CALAMITAS.get(), 4)
                .pattern("B B")
                .pattern("RSR")
                .pattern("GPG")
                .define('S', OOTCItemRegistry.SPOOL_EMPTY.get())
                .define('R', Items.RED_DYE)
                .define('G', Items.GOLD_INGOT)
                .define('B', Items.BONE)
                .define('P', Items.BLAZE_POWDER)
                .unlockedBy("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "crafting/spools/spool_supreme_calamitas"));


        /*
        *** Weapons
         */

        // Dawnmaker
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_DAWNMAKER.get()),
                        Ingredient.of(Items.IRON_SWORD),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.DAWNMAKER.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/weapons/dawnmaker"));

        // War Flaming Lance
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_WAR_FLAMING_LANCE.get()),
                        Ingredient.of(Items.IRON_SWORD),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.WAR_FLAMING_LANCE.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/weapons/war_flaming_lance"));

        /*
        *** Armor
         */

        // Frieren
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_FRIEREN.get()),
                        Ingredient.of(Items.LEATHER_HELMET),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.FRIEREN_HELMET.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/frieren/frieren_helmet"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_FRIEREN.get()),
                        Ingredient.of(Items.LEATHER_CHESTPLATE),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.FRIEREN_CHESTPLATE.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/frieren/frieren_chestplate"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_FRIEREN.get()),
                        Ingredient.of(Items.LEATHER_LEGGINGS),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.FRIEREN_LEGGINGS.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/frieren/frieren_leggings"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_FRIEREN.get()),
                        Ingredient.of(Items.LEATHER_BOOTS),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.FRIEREN_BOOTS.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/frieren/frieren_boots"));

        // Giorno Giovanna
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_GIORNO_GIOVANNA.get()),
                        Ingredient.of(Items.LEATHER_HELMET),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.GIORNO_GIOVANNA_HELMET.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/giorno_giovanna/giorno_giovanna_helmet"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_GIORNO_GIOVANNA.get()),
                        Ingredient.of(Items.LEATHER_CHESTPLATE),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.GIORNO_GIOVANNA_CHESTPLATE.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/giorno_giovanna/giorno_giovanna_chestplate"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_GIORNO_GIOVANNA.get()),
                        Ingredient.of(Items.LEATHER_LEGGINGS),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.GIORNO_GIOVANNA_LEGGINGS.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/giorno_giovanna/giorno_giovanna_leggings"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_GIORNO_GIOVANNA.get()),
                        Ingredient.of(Items.LEATHER_BOOTS),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.GIORNO_GIOVANNA_BOOTS.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/giorno_giovanna/giorno_giovanna_boots"));

        // Freddy Fazbear
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_FREDDY_FAZBEAR.get()),
                        Ingredient.of(Items.LEATHER_HELMET),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.FREDDY_FAZBEAR_HELMET.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/freddy_fazbear/freddy_fazbear_helmet"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_FREDDY_FAZBEAR.get()),
                        Ingredient.of(Items.LEATHER_CHESTPLATE),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.FREDDY_FAZBEAR_CHESTPLATE.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/freddy_fazbear/freddy_fazbear_chestplate"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_FREDDY_FAZBEAR.get()),
                        Ingredient.of(Items.LEATHER_LEGGINGS),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.FREDDY_FAZBEAR_LEGGINGS.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/freddy_fazbear/freddy_fazbear_leggings"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_FREDDY_FAZBEAR.get()),
                        Ingredient.of(Items.LEATHER_BOOTS),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.FREDDY_FAZBEAR_BOOTS.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/freddy_fazbear/freddy_fazbear_boots"));

        // Fredbear
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_FREDBEAR.get()),
                        Ingredient.of(Items.LEATHER_HELMET),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.FREDBEAR_HELMET.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/fredbear/fredbear_helmet"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_FREDBEAR.get()),
                        Ingredient.of(Items.LEATHER_CHESTPLATE),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.FREDBEAR_CHESTPLATE.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/fredbear/fredbear_chestplate"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_FREDBEAR.get()),
                        Ingredient.of(Items.LEATHER_LEGGINGS),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.FREDBEAR_LEGGINGS.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/fredbear/fredbear_leggings"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_FREDBEAR.get()),
                        Ingredient.of(Items.LEATHER_BOOTS),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.FREDBEAR_BOOTS.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/fredbear/fredbear_boots"));

        // Herta Puppet
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_HERTA_PUPPET.get()),
                        Ingredient.of(Items.LEATHER_HELMET),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.HERTA_PUPPET_HELMET.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/herta_puppet/herta_puppet_helmet"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_HERTA_PUPPET.get()),
                        Ingredient.of(Items.LEATHER_CHESTPLATE),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.HERTA_PUPPET_CHESTPLATE.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/herta_puppet/herta_puppet_chestplate"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_HERTA_PUPPET.get()),
                        Ingredient.of(Items.LEATHER_LEGGINGS),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.HERTA_PUPPET_LEGGINGS.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/herta_puppet/herta_puppet_leggings"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_HERTA_PUPPET.get()),
                        Ingredient.of(Items.LEATHER_BOOTS),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.HERTA_PUPPET_BOOTS.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/herta_puppet/herta_puppet_boots"));

        // Project Sekai
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_PROJECT_SEKAI.get()),
                        Ingredient.of(Items.LEATHER_HELMET),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.PROJECT_SEKAI_HELMET.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/project_sekai/project_sekai_helmet"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_PROJECT_SEKAI.get()),
                        Ingredient.of(Items.LEATHER_CHESTPLATE),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.PROJECT_SEKAI_CHESTPLATE.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/project_sekai/project_sekai_chestplate"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_PROJECT_SEKAI.get()),
                        Ingredient.of(Items.LEATHER_LEGGINGS),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.PROJECT_SEKAI_LEGGINGS.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/project_sekai/project_sekai_leggings"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_PROJECT_SEKAI.get()),
                        Ingredient.of(Items.LEATHER_BOOTS),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.PROJECT_SEKAI_BOOTS.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/project_sekai/project_sekai_boots"));

        // Rotten Girl
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_ROTTEN_GIRL.get()),
                        Ingredient.of(Items.LEATHER_HELMET),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.ROTTEN_GIRL_HELMET.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/rotten_girl/rotten_girl_helmet"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_ROTTEN_GIRL.get()),
                        Ingredient.of(Items.LEATHER_CHESTPLATE),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.ROTTEN_GIRL_CHESTPLATE.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/rotten_girl/rotten_girl_chestplate"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_ROTTEN_GIRL.get()),
                        Ingredient.of(Items.LEATHER_LEGGINGS),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.ROTTEN_GIRL_LEGGINGS.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/rotten_girl/rotten_girl_leggings"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_ROTTEN_GIRL.get()),
                        Ingredient.of(Items.LEATHER_BOOTS),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.ROTTEN_GIRL_BOOTS.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/rotten_girl/rotten_girl_boots"));

        // Neru
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_NERU.get()),
                        Ingredient.of(Items.LEATHER_HELMET),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.NERU_HELMET.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/neru/neru_helmet"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_NERU.get()),
                        Ingredient.of(Items.LEATHER_CHESTPLATE),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.NERU_CHESTPLATE.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/neru/neru_chestplate"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_NERU.get()),
                        Ingredient.of(Items.LEATHER_LEGGINGS),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.NERU_LEGGINGS.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/neru/neru_leggings"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_NERU.get()),
                        Ingredient.of(Items.LEATHER_BOOTS),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.NERU_BOOTS.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/neru/neru_boots"));

        // Supreme Calamitas
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_SUPREME_CALAMITAS.get()),
                        Ingredient.of(Items.LEATHER_HELMET),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.SUPREME_CALAMITAS_HELMET.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/supreme_calamitas/supreme_calamitas_helmet"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_SUPREME_CALAMITAS.get()),
                        Ingredient.of(Items.LEATHER_CHESTPLATE),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.SUPREME_CALAMITAS_CHESTPLATE.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/supreme_calamitas/supreme_calamitas_chestplate"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_SUPREME_CALAMITAS.get()),
                        Ingredient.of(Items.LEATHER_LEGGINGS),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.SUPREME_CALAMITAS_LEGGINGS.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/supreme_calamitas/supreme_calamitas_leggings"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_SUPREME_CALAMITAS.get()),
                        Ingredient.of(Items.LEATHER_BOOTS),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.SUPREME_CALAMITAS_BOOTS.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/supreme_calamitas/supreme_calamitas_boots"));

        // Synth V2
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_SYNTHV2.get()),
                        Ingredient.of(Items.LEATHER_HELMET),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.SYNTHV2_HELMET.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/synth_v2/synth_v2_helmet"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_SYNTHV2.get()),
                        Ingredient.of(Items.LEATHER_CHESTPLATE),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.SYNTHV2_CHESTPLATE.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/synth_v2/synth_v2_chestplate"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_SYNTHV2.get()),
                        Ingredient.of(Items.LEATHER_LEGGINGS),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.SYNTHV2_LEGGINGS.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/synth_v2/synth_v2_leggings"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_SYNTHV2.get()),
                        Ingredient.of(Items.LEATHER_BOOTS),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.SYNTHV2_BOOTS.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/synth_v2/synth_v2_boots"));

        // Utau
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_UTAU.get()),
                        Ingredient.of(Items.LEATHER_HELMET),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.UTAU_HELMET.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/utau/utau_helmet"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_UTAU.get()),
                        Ingredient.of(Items.LEATHER_CHESTPLATE),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.UTAU_CHESTPLATE.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/utau/utau_chestplate"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_UTAU.get()),
                        Ingredient.of(Items.LEATHER_LEGGINGS),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.UTAU_LEGGINGS.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/utau/utau_leggings"));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(OOTCItemRegistry.SPOOL_UTAU.get()),
                        Ingredient.of(Items.LEATHER_BOOTS),
                        Ingredient.of(Items.AIR),
                        RecipeCategory.COMBAT,
                        OOTCItemRegistry.UTAU_BOOTS.get())
                .unlocks("has_spool", has(OOTCItemRegistry.SPOOL_EMPTY.get()))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(OutOfTheCloset.MOD_ID, "smithing/armor/utau/utau_boots"));


    }
}