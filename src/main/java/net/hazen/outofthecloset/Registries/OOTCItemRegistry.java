package net.hazen.outofthecloset.Registries;

import net.hazen.outofthecloset.Items.Armor.FNAF.Fredbear.FredbearArmorItem;
import net.hazen.outofthecloset.Items.Armor.FNAF.FreddyFazbear.FreddyFazbearArmorItem;
import net.hazen.outofthecloset.Items.Armor.Frieren.FrierenArmorItem;
import net.hazen.outofthecloset.Items.Armor.GiornoGiovanna.GiornoGiovannaArmorItem;
import net.hazen.outofthecloset.Items.Armor.HertaPuppet.HertaPuppetArmorItem;
import net.hazen.outofthecloset.Items.Armor.Miku.ProjectSekai.ProjectSekaiArmorItem;
import net.hazen.outofthecloset.Items.Armor.Miku.RottenGirl.RottenGirlArmorItem;
import net.hazen.outofthecloset.Items.Armor.Neru.NeruArmorItem;
import net.hazen.outofthecloset.Items.Armor.SupremeCalamitas.SupremeCalamitasArmorItem;
import net.hazen.outofthecloset.Items.Armor.Teto.SynthV2.SynthV2ArmorItem;
import net.hazen.outofthecloset.Items.Armor.Teto.Utau.UtauArmorItem;
import net.hazen.outofthecloset.Items.Weapons.References.HonkaiStarRail.Dawnmaker.DawnmakerItem;
import net.hazen.outofthecloset.Items.Weapons.References.HonkaiStarRail.WarFlamingLance.WarFlamingLanceItem;
import net.hazen.outofthecloset.OutOfTheCloset;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Collection;

public class OOTCItemRegistry {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(OutOfTheCloset.MOD_ID);

    /*
    *** Spools
     */

    // Empty
    public static final DeferredHolder<Item, Item> SPOOL_EMPTY = ITEMS.register("spool_empty",
            () -> new Item(new Item.Properties())
    );

    // Weapons

    // Dawnmaker
    public static final DeferredHolder<Item, Item> SPOOL_DAWNMAKER = ITEMS.register("spool_dawnmaker",
            () -> new Item(new Item.Properties())
    );

    // War Flaming Lance
    public static final DeferredHolder<Item, Item> SPOOL_WAR_FLAMING_LANCE = ITEMS.register("spool_war_flaming_lance",
            () -> new Item(new Item.Properties())
    );

    // Armor

    // Frieren
    public static final DeferredHolder<Item, Item> SPOOL_FRIEREN = ITEMS.register("spool_frieren",
            () -> new Item(new Item.Properties())
    );

    // Giorno Giovanna
    public static final DeferredHolder<Item, Item> SPOOL_GIORNO_GIOVANNA = ITEMS.register("spool_giorno_giovanna",
            () -> new Item(new Item.Properties())
    );

    // Freddy Fazbear
    public static final DeferredHolder<Item, Item> SPOOL_FREDDY_FAZBEAR = ITEMS.register("spool_freddy_fazbear",
            () -> new Item(new Item.Properties())
    );

    // Fredbear
    public static final DeferredHolder<Item, Item> SPOOL_FREDBEAR = ITEMS.register("spool_fredbear",
            () -> new Item(new Item.Properties())
    );

    // Herta Puppet
    public static final DeferredHolder<Item, Item> SPOOL_HERTA_PUPPET = ITEMS.register("spool_herta_puppet",
            () -> new Item(new Item.Properties())
    );

    // Project Sekai
    public static final DeferredHolder<Item, Item> SPOOL_PROJECT_SEKAI = ITEMS.register("spool_project_sekai",
            () -> new Item(new Item.Properties())
    );

    // Rotten Girl
    public static final DeferredHolder<Item, Item> SPOOL_ROTTEN_GIRL = ITEMS.register("spool_rotten_girl",
            () -> new Item(new Item.Properties())
    );

    // Neru
    public static final DeferredHolder<Item, Item> SPOOL_NERU = ITEMS.register("spool_neru",
            () -> new Item(new Item.Properties())
    );

    // Supreme Calamitas
    public static final DeferredHolder<Item, Item> SPOOL_SUPREME_CALAMITAS  = ITEMS.register("spool_supreme_calamitas",
            () -> new Item(new Item.Properties())
    );

    // SynthV2
    public static final DeferredHolder<Item, Item> SPOOL_SYNTHV2  = ITEMS.register("spool_synthv2",
            () -> new Item(new Item.Properties())
    );

    // Utau
    public static final DeferredHolder<Item, Item> SPOOL_UTAU  = ITEMS.register("spool_utau",
            () -> new Item(new Item.Properties())
    );


    /*
    *** Weapons
     */

    // Dawnmaker
    public static final DeferredHolder<Item, Item> DAWNMAKER = ITEMS.register
            ("dawnmaker", DawnmakerItem::new);

    // War Flaming Lance
    public static final DeferredHolder<Item, Item> WAR_FLAMING_LANCE = ITEMS.register
            ("war_flaming_lance", WarFlamingLanceItem::new);


    /*
    *** Armor
     */


    // Frieren
    public static final DeferredHolder<Item, Item> FRIEREN_HELMET = ITEMS.register("frieren_helmet", () -> new FrierenArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .durability(ArmorItem.Type.HELMET.getDurability(5))
    ));

    public static final DeferredHolder<Item, Item> FRIEREN_CHESTPLATE = ITEMS.register("frieren_chestplate", () -> new FrierenArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .durability(ArmorItem.Type.CHESTPLATE.getDurability(5))
    ));

    public static final DeferredHolder<Item, Item> FRIEREN_LEGGINGS = ITEMS.register("frieren_leggings", () -> new FrierenArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .durability(ArmorItem.Type.LEGGINGS.getDurability(5))
    ));

    public static final DeferredHolder<Item, Item> FRIEREN_BOOTS = ITEMS.register("frieren_boots", () -> new FrierenArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(5))
    ));



    // Giorno Giovanna
    public static final DeferredHolder<Item, Item> GIORNO_GIOVANNA_HELMET = ITEMS.register("giorno_giovanna_helmet", () -> new GiornoGiovannaArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .durability(ArmorItem.Type.HELMET.getDurability(5))
    ));

    public static final DeferredHolder<Item, Item> GIORNO_GIOVANNA_CHESTPLATE = ITEMS.register("giorno_giovanna_chestplate", () -> new GiornoGiovannaArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .durability(ArmorItem.Type.CHESTPLATE.getDurability(5))
    ));

    public static final DeferredHolder<Item, Item> GIORNO_GIOVANNA_LEGGINGS = ITEMS.register("giorno_giovanna_leggings", () -> new GiornoGiovannaArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .durability(ArmorItem.Type.LEGGINGS.getDurability(5))
    ));

    public static final DeferredHolder<Item, Item> GIORNO_GIOVANNA_BOOTS = ITEMS.register("giorno_giovanna_boots", () -> new GiornoGiovannaArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(5))
    ));


    // Freddy Fazbear
    public static final DeferredHolder<Item, Item> FREDDY_FAZBEAR_HELMET = ITEMS.register("freddy_fazbear_helmet", () -> new FreddyFazbearArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .durability(ArmorItem.Type.HELMET.getDurability(5))
    ));

    public static final DeferredHolder<Item, Item> FREDDY_FAZBEAR_CHESTPLATE = ITEMS.register("freddy_fazbear_chestplate", () -> new FreddyFazbearArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .durability(ArmorItem.Type.CHESTPLATE.getDurability(5))
    ));

    public static final DeferredHolder<Item, Item> FREDDY_FAZBEAR_LEGGINGS = ITEMS.register("freddy_fazbear_leggings", () -> new FreddyFazbearArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .durability(ArmorItem.Type.LEGGINGS.getDurability(5))
    ));

    public static final DeferredHolder<Item, Item> FREDDY_FAZBEAR_BOOTS = ITEMS.register("freddy_fazbear_boots", () -> new FreddyFazbearArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(5))
    ));


    // Fredbear
    public static final DeferredHolder<Item, Item> FREDBEAR_HELMET = ITEMS.register("fredbear_helmet", () -> new FredbearArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .durability(ArmorItem.Type.HELMET.getDurability(5))
    ));

    public static final DeferredHolder<Item, Item> FREDBEAR_CHESTPLATE = ITEMS.register("fredbear_chestplate", () -> new FredbearArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .durability(ArmorItem.Type.CHESTPLATE.getDurability(5))
    ));

    public static final DeferredHolder<Item, Item> FREDBEAR_LEGGINGS = ITEMS.register("fredbear_leggings", () -> new FredbearArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .durability(ArmorItem.Type.LEGGINGS.getDurability(5))
    ));

    public static final DeferredHolder<Item, Item> FREDBEAR_BOOTS = ITEMS.register("fredbear_boots", () -> new FredbearArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(5))
    ));


    // Herta Puppet
    public static final DeferredHolder<Item, Item> HERTA_PUPPET_HELMET = ITEMS.register("herta_puppet_helmet", () -> new HertaPuppetArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .durability(ArmorItem.Type.HELMET.getDurability(5))
    ));
    public static final DeferredHolder<Item, Item> HERTA_PUPPET_CHESTPLATE = ITEMS.register("herta_puppet_chestplate", () -> new HertaPuppetArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .durability(ArmorItem.Type.CHESTPLATE.getDurability(5))
    ));

    public static final DeferredHolder<Item, Item> HERTA_PUPPET_LEGGINGS = ITEMS.register("herta_puppet_leggings", () -> new HertaPuppetArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .durability(ArmorItem.Type.LEGGINGS.getDurability(5))
    ));

    public static final DeferredHolder<Item, Item> HERTA_PUPPET_BOOTS = ITEMS.register("herta_puppet_boots", () -> new HertaPuppetArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(5))
    ));


    // Project Sekai
    public static final DeferredHolder<Item, Item> PROJECT_SEKAI_HELMET = ITEMS.register("project_sekai_helmet", () -> new ProjectSekaiArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .durability(ArmorItem.Type.HELMET.getDurability(5))
    ));
    public static final DeferredHolder<Item, Item> PROJECT_SEKAI_CHESTPLATE = ITEMS.register("project_sekai_chestplate", () -> new ProjectSekaiArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .durability(ArmorItem.Type.CHESTPLATE.getDurability(5))
    ));

    public static final DeferredHolder<Item, Item> PROJECT_SEKAI_LEGGINGS = ITEMS.register("project_sekai_leggings", () -> new ProjectSekaiArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .durability(ArmorItem.Type.LEGGINGS.getDurability(5))
    ));

    public static final DeferredHolder<Item, Item> PROJECT_SEKAI_BOOTS = ITEMS.register("project_sekai_boots", () -> new ProjectSekaiArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(5))
    ));


    // Rotten Girl
    public static final DeferredHolder<Item, Item> ROTTEN_GIRL_HELMET = ITEMS.register("rotten_girl_helmet", () -> new RottenGirlArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .durability(ArmorItem.Type.HELMET.getDurability(5))
    ));
    public static final DeferredHolder<Item, Item> ROTTEN_GIRL_CHESTPLATE = ITEMS.register("rotten_girl_chestplate", () -> new RottenGirlArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .durability(ArmorItem.Type.CHESTPLATE.getDurability(5))
    ));

    public static final DeferredHolder<Item, Item> ROTTEN_GIRL_LEGGINGS = ITEMS.register("rotten_girl_leggings", () -> new RottenGirlArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .durability(ArmorItem.Type.LEGGINGS.getDurability(5))
    ));

    public static final DeferredHolder<Item, Item> ROTTEN_GIRL_BOOTS = ITEMS.register("rotten_girl_boots", () -> new RottenGirlArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(5))
    ));


    // Neru
    public static final DeferredHolder<Item, Item> NERU_HELMET = ITEMS.register("neru_helmet", () -> new NeruArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .durability(ArmorItem.Type.HELMET.getDurability(5))
    ));
    public static final DeferredHolder<Item, Item> NERU_CHESTPLATE = ITEMS.register("neru_chestplate", () -> new NeruArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .durability(ArmorItem.Type.CHESTPLATE.getDurability(5))
    ));

    public static final DeferredHolder<Item, Item> NERU_LEGGINGS = ITEMS.register("neru_leggings", () -> new NeruArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .durability(ArmorItem.Type.LEGGINGS.getDurability(5))
    ));

    public static final DeferredHolder<Item, Item> NERU_BOOTS = ITEMS.register("neru_boots", () -> new NeruArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(5))
    ));


    // Supreme Calamitas
    public static final DeferredHolder<Item, Item> SUPREME_CALAMITAS_HELMET = ITEMS.register("supreme_calamitas_helmet", () -> new SupremeCalamitasArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .durability(ArmorItem.Type.HELMET.getDurability(5))
    ));
    public static final DeferredHolder<Item, Item> SUPREME_CALAMITAS_CHESTPLATE = ITEMS.register("supreme_calamitas_chestplate", () -> new SupremeCalamitasArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .durability(ArmorItem.Type.CHESTPLATE.getDurability(5))
    ));

    public static final DeferredHolder<Item, Item> SUPREME_CALAMITAS_LEGGINGS = ITEMS.register("supreme_calamitas_leggings", () -> new SupremeCalamitasArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .durability(ArmorItem.Type.LEGGINGS.getDurability(5))
    ));

    public static final DeferredHolder<Item, Item> SUPREME_CALAMITAS_BOOTS = ITEMS.register("supreme_calamitas_boots", () -> new SupremeCalamitasArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(5))
    ));


    // SynthV2
    public static final DeferredHolder<Item, Item> SYNTHV2_HELMET = ITEMS.register("synthv2_helmet", () -> new SynthV2ArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .durability(ArmorItem.Type.HELMET.getDurability(5))
    ));
    public static final DeferredHolder<Item, Item> SYNTHV2_CHESTPLATE = ITEMS.register("synthv2_chestplate", () -> new SynthV2ArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .durability(ArmorItem.Type.CHESTPLATE.getDurability(5))
    ));

    public static final DeferredHolder<Item, Item> SYNTHV2_LEGGINGS = ITEMS.register("synthv2_leggings", () -> new SynthV2ArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .durability(ArmorItem.Type.LEGGINGS.getDurability(5))
    ));

    public static final DeferredHolder<Item, Item> SYNTHV2_BOOTS = ITEMS.register("synthv2_boots", () -> new SynthV2ArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(5))
    ));


    // Utau
    public static final DeferredHolder<Item, Item> UTAU_HELMET = ITEMS.register("utau_helmet", () -> new UtauArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .durability(ArmorItem.Type.HELMET.getDurability(5))
    ));
    public static final DeferredHolder<Item, Item> UTAU_CHESTPLATE = ITEMS.register("utau_chestplate", () -> new UtauArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .durability(ArmorItem.Type.CHESTPLATE.getDurability(5))
    ));

    public static final DeferredHolder<Item, Item> UTAU_LEGGINGS = ITEMS.register("utau_leggings", () -> new UtauArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .durability(ArmorItem.Type.LEGGINGS.getDurability(5))
    ));

    public static final DeferredHolder<Item, Item> UTAU_BOOTS = ITEMS.register("utau_boots", () -> new UtauArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(5))
    ));




    public static Collection<DeferredHolder<Item, ? extends Item>> getOOTCItems()
    {
        return ITEMS.getEntries();
    }

    public static void register(IEventBus eventBus)
    {
        ITEMS.register(eventBus);
    }
}
