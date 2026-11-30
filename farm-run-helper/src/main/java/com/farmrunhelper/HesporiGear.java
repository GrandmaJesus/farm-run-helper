package com.farmrunhelper;

import net.runelite.api.gameval.ItemID;

/**
 * Gear suggested for the Hespori fight, best first in each slot. Only suggested: nothing here is required.
 */
final class HesporiGear
{
	private HesporiGear()
	{
	}

	static final String[] SLOTS = {"Weapon (slash is best)", "Special attack", "Head", "Body", "Legs", "Shield", "Cape", "Neck", "Hands", "Feet", "Ring", "Food", "Boost", "Prayer"};

	// For each slot: item names and their item ids, in the same order
	static final String[][] NAMES = {
		{"Abyssal tentacle", "Blade of saeldor (c)", "Blade of saeldor", "Abyssal whip", "Dragon scimitar", "Rune scimitar"},
		{"Dragon claws", "Dragon dagger(p++)", "Dragon dagger(p+)", "Dragon dagger(p)", "Dragon dagger"},
		{"Torva full helm", "Neitiznot faceguard", "Helm of neitiznot", "Berserker helm"},
		{"Torva platebody", "Bandos chestplate", "Fighter torso", "Dragon chainbody", "Rune platebody"},
		{"Torva platelegs", "Bandos tassets", "Obsidian platelegs", "Dragon platelegs", "Rune platelegs"},
		{"Avernic defender", "Dragon defender", "Rune defender"},
		{"Infernal cape", "Fire cape"},
		{"Amulet of torture", "Amulet of fury", "Amulet of glory(6)", "Amulet of glory(5)", "Amulet of glory(4)", "Amulet of glory(3)", "Amulet of glory(2)", "Amulet of glory(1)", "Amulet of eternal glory", "Amulet of strength"},
		{"Ferocious gloves", "Barrows gloves", "Dragon gloves"},
		{"Primordial boots", "Dragon boots", "Rune boots"},
		{"Ultor ring", "Berserker ring (i)", "Berserker ring", "Brimstone ring"},
		{"Shark", "Manta ray", "Anglerfish", "Cooked karambwan", "Monkfish", "Lobster"},
		{"Divine super combat potion(4)", "Super combat potion(4)", "Super combat potion(3)", "Super combat potion(2)", "Super combat potion(1)"},
		{"Prayer potion(4)", "Prayer potion(3)", "Prayer potion(2)", "Prayer potion(1)", "Super restore(4)", "Super restore(3)"}
	};

	static final int[][][] IDS = {
		{{ItemID.ABYSSAL_TENTACLE}, {ItemID.BLADE_OF_SAELDOR_INFINITE, ItemID.BLADE_OF_SAELDOR_INFINITE_ITHELL, ItemID.BLADE_OF_SAELDOR_INFINITE_IORWERTH, ItemID.BLADE_OF_SAELDOR_INFINITE_TRAHAEARN, ItemID.BLADE_OF_SAELDOR_INFINITE_CADARN, ItemID.BLADE_OF_SAELDOR_INFINITE_CRWYS, ItemID.BLADE_OF_SAELDOR_INFINITE_MEILYR, ItemID.BLADE_OF_SAELDOR_INFINITE_AMLODD}, {ItemID.BLADE_OF_SAELDOR}, {ItemID.ABYSSAL_WHIP}, {ItemID.DRAGON_SCIMITAR}, {ItemID.RUNE_SCIMITAR, ItemID.RUNE_SCIMITAR_GUTHIX, ItemID.RUNE_SCIMITAR_SARADOMIN, ItemID.RUNE_SCIMITAR_ZAMORAK, ItemID.HW21_RUNE_SCIMITAR}},
		{{ItemID.DRAGON_CLAWS}, {ItemID.DRAGON_DAGGER_P__}, {ItemID.DRAGON_DAGGER_P_}, {ItemID.DRAGON_DAGGER_P}, {ItemID.DRAGON_DAGGER}},
		{{ItemID.TORVA_HELM, ItemID.TORVA_HELM_LEGACY}, {ItemID.NEITIZNOT_FACEGUARD}, {ItemID.FRIS_KINGLY_HELM}, {ItemID.VIKING_HELMET_CRUSH}},
		{{ItemID.TORVA_CHEST, ItemID.TORVA_CHEST_LEGACY}, {ItemID.BANDOS_CHESTPLATE}, {ItemID.BARBASSAULT_PENANCE_FIGHTER_TORSO}, {ItemID.DRAGON_CHAINBODY}, {ItemID.RUNE_PLATEBODY}},
		{{ItemID.TORVA_LEGS, ItemID.TORVA_LEGS_LEGACY}, {ItemID.BANDOS_SKIRT}, {ItemID.OBSIDIAN_PLATELEGS}, {ItemID.DRAGON_PLATELEGS}, {ItemID.RUNE_PLATELEGS}},
		{{ItemID.INFERNAL_DEFENDER}, {ItemID.DRAGON_PARRYINGDAGGER}, {ItemID.RUNE_PARRYINGDAGGER}},
		{{ItemID.INFERNAL_CAPE}, {ItemID.TZHAAR_CAPE_FIRE}},
		{{ItemID.ZENYTE_AMULET_ENCHANTED}, {ItemID.ENCHANTED_ONYX_AMULET}, {ItemID.AMULET_OF_GLORY_6}, {ItemID.AMULET_OF_GLORY_5}, {ItemID.AMULET_OF_GLORY_4}, {ItemID.AMULET_OF_GLORY_3}, {ItemID.AMULET_OF_GLORY_2}, {ItemID.AMULET_OF_GLORY_1}, {ItemID.AMULET_OF_GLORY_INF}, {ItemID.AMULET_OF_STRENGTH}},
		{{ItemID.FEROCIOUS_GLOVES}, {ItemID.HUNDRED_GAUNTLETS_LEVEL_10}, {ItemID.HUNDRED_GAUNTLETS_LEVEL_9}},
		{{ItemID.PRIMORDIAL_BOOTS}, {ItemID.DRAGON_BOOTS}, {ItemID.RUNE_ARMOURED_BOOTS}},
		{{ItemID.ULTOR_RING}, {ItemID.NZONE_BERZERKER_RING, ItemID.SW_BERZERKER_RING, ItemID.PVPA_BERZERKER_RING}, {ItemID.BERZERKER_RING}, {ItemID.BRIMSTONE_RING}},
		{{ItemID.SHARK}, {ItemID.MANTARAY}, {ItemID.ANGLERFISH}, {ItemID.TBWT_COOKED_KARAMBWAN}, {ItemID.MONKFISH}, {ItemID.LOBSTER}},
		{{ItemID._4DOSEDIVINECOMBAT}, {ItemID._4DOSE2COMBAT}, {ItemID._3DOSE2COMBAT}, {ItemID._2DOSE2COMBAT}, {ItemID._1DOSE2COMBAT}},
		{{ItemID._4DOSEPRAYERRESTORE}, {ItemID._3DOSEPRAYERRESTORE}, {ItemID._2DOSEPRAYERRESTORE}, {ItemID._1DOSEPRAYERRESTORE}, {ItemID._4DOSE2RESTORE}, {ItemID._3DOSE2RESTORE}}
	};

	// Antipoisons and antivenoms, best first
	static final String[] POISON_NAMES = {"Anti-venom+(4)", "Anti-venom+(3)", "Anti-venom+(2)", "Anti-venom+(1)", "Anti-venom(4)", "Anti-venom(3)", "Anti-venom(2)", "Anti-venom(1)", "Antidote++(4)", "Antidote++(3)", "Antidote++(2)", "Antidote++(1)", "Antidote+(4)", "Antidote+(3)", "Antidote+(2)", "Antidote+(1)", "Superantipoison(4)", "Superantipoison(3)", "Superantipoison(2)", "Superantipoison(1)", "Antipoison(4)", "Antipoison(3)", "Antipoison(2)", "Antipoison(1)"};
	static final int[][] POISON_IDS = {{ItemID.ANTIVENOM_4}, {ItemID.ANTIVENOM_3}, {ItemID.ANTIVENOM_2}, {ItemID.ANTIVENOM_1}, {ItemID.ANTIVENOM4}, {ItemID.ANTIVENOM3}, {ItemID.ANTIVENOM2}, {ItemID.ANTIVENOM1}, {ItemID.ANTIDOTE__4}, {ItemID.ANTIDOTE__3}, {ItemID.ANTIDOTE__2}, {ItemID.ANTIDOTE__1}, {ItemID.ANTIDOTE_4}, {ItemID.ANTIDOTE_3}, {ItemID.ANTIDOTE_2}, {ItemID.ANTIDOTE_1}, {ItemID._4DOSE2ANTIPOISON}, {ItemID._3DOSE2ANTIPOISON}, {ItemID._2DOSE2ANTIPOISON}, {ItemID._1DOSE2ANTIPOISON}, {ItemID._4DOSEANTIPOISON}, {ItemID._3DOSEANTIPOISON}, {ItemID._2DOSEANTIPOISON}, {ItemID._1DOSEANTIPOISON}};
}
