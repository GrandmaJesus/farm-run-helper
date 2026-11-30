package com.farmrunhelper;

import net.runelite.api.gameval.ItemID;

/**
 * How you get to a fairy ring when a route needs one and you aren't near one.
 */
public enum FairyRingStart
{
	AUTO("Auto (nearest ring)", null, null),
	HOUSE("House fairy ring", "teleport to your house and use its fairy ring", null),
	QUEST_CAPE("Quest point cape (BLR)", "Quest point cape -> Legends' Guild, fairy ring BLR is just outside",
		new int[]{ItemID.SKILLCAPE_QP, ItemID.SKILLCAPE_QP_TRIMMED}),
	SALVE_GRAVEYARD("Salve Graveyard Teleport (CKS)", "Salve Graveyard Teleport (Arceuus spell or tab), then walk to fairy ring CKS",
		new int[]{ItemID.TELETAB_SALVE}),
	RING_OF_WEALTH("Ring of wealth (CIP)", "Ring of wealth -> Miscellania, then walk to fairy ring CIP",
		new int[]{ItemID.RING_OF_WEALTH_5, ItemID.RING_OF_WEALTH_4, ItemID.RING_OF_WEALTH_3, ItemID.RING_OF_WEALTH_2, ItemID.RING_OF_WEALTH_1, ItemID.RING_OF_WEALTH_I5, ItemID.RING_OF_WEALTH_I4, ItemID.RING_OF_WEALTH_I3, ItemID.RING_OF_WEALTH_I2, ItemID.RING_OF_WEALTH_I1}),
	NECKLACE_OF_PASSAGE("Necklace of passage (DIS)", "Necklace of passage -> Wizards' Tower, then walk to fairy ring DIS",
		new int[]{ItemID.NECKLACE_OF_PASSAGE_5, ItemID.NECKLACE_OF_PASSAGE_4, ItemID.NECKLACE_OF_PASSAGE_3, ItemID.NECKLACE_OF_PASSAGE_2, ItemID.NECKLACE_OF_PASSAGE_1}),
	ARCEUUS_LIBRARY("Arceuus Library Teleport (CIS)", "Arceuus Library Teleport (Arceuus spell or tab), then walk to fairy ring CIS",
		new int[]{ItemID.TELETAB_LUMBRIDGE}),
	PISCATORIS("Piscatoris teleport (AKQ)", "Piscatoris teleport scroll, then walk to fairy ring AKQ",
		new int[]{ItemID.TELEPORTSCROLL_PISCATORIS}),
	HUNTER_CAPE("Hunter cape (AKS)", "Hunter cape -> Feldip Hills, then walk to fairy ring AKS",
		new int[]{ItemID.SKILLCAPE_HUNTING, ItemID.SKILLCAPE_HUNTING_TRIMMED}),
	BATTLEFRONT("Battlefront Teleport (CIR)", "Battlefront Teleport (spell or tab), then walk to fairy ring CIR",
		new int[]{}),
	ARDOUGNE_CLOAK("Ardougne cloak (DJP)", "Ardougne cloak -> Kandarin Monastery, then walk to fairy ring DJP",
		new int[]{ItemID.ARDY_CAPE_EASY, ItemID.ARDY_CAPE_MEDIUM, ItemID.ARDY_CAPE_HARD, ItemID.ARDY_CAPE_ELITE, ItemID.SKILLCAPE_MAX_ARDY}),
	FELDIP_HILLS("Feldip hills teleport (AKS)", "Feldip hills teleport scroll, then walk to fairy ring AKS",
		new int[]{ItemID.TELEPORTSCROLL_FELDIP}),
	KHARYRLL("Kharyrll Teleport (CKS)", "Kharyrll Teleport (Ancient spell or tab), then walk to fairy ring CKS",
		new int[]{}),
	SKILLS_COOKING("Skills necklace (DKR)", "Skills necklace -> Cooking Guild, then walk to fairy ring DKR",
		new int[]{ItemID.JEWL_NECKLACE_OF_SKILLS_1, ItemID.JEWL_NECKLACE_OF_SKILLS_2, ItemID.JEWL_NECKLACE_OF_SKILLS_3, ItemID.JEWL_NECKLACE_OF_SKILLS_4, ItemID.JEWL_NECKLACE_OF_SKILLS_5, ItemID.JEWL_NECKLACE_OF_SKILLS_6}),
	FENKENSTRAIN("Fenkenstrain's Castle Teleport (ALQ)", "Fenkenstrain's Castle Teleport (Arceuus spell or tab), then walk to fairy ring ALQ",
		new int[]{}),
	GLORY_EDGEVILLE("Amulet of glory (DKR)", "Amulet of glory -> Edgeville, then walk to fairy ring DKR",
		new int[]{ItemID.AMULET_OF_GLORY_1, ItemID.AMULET_OF_GLORY_2, ItemID.AMULET_OF_GLORY_3, ItemID.AMULET_OF_GLORY_4, ItemID.AMULET_OF_GLORY_5, ItemID.AMULET_OF_GLORY_6, ItemID.TRAIL_AMULET_OF_GLORY_1, ItemID.TRAIL_AMULET_OF_GLORY_2, ItemID.TRAIL_AMULET_OF_GLORY_3, ItemID.TRAIL_AMULET_OF_GLORY_4, ItemID.TRAIL_AMULET_OF_GLORY_5, ItemID.TRAIL_AMULET_OF_GLORY_6}),
	KANDARIN_HEADGEAR("Kandarin headgear (BLR)", "Kandarin headgear teleport, then walk to fairy ring BLR",
		new int[]{ItemID.SEERS_HEADBAND_HARD, ItemID.SEERS_HEADBAND_ELITE}),
	RING_OF_WEALTH_GE("Ring of wealth, Grand Exchange (DKR)", "Ring of wealth -> Grand Exchange, then walk to fairy ring DKR",
		new int[]{ItemID.RING_OF_WEALTH_5, ItemID.RING_OF_WEALTH_4, ItemID.RING_OF_WEALTH_3, ItemID.RING_OF_WEALTH_2, ItemID.RING_OF_WEALTH_1, ItemID.RING_OF_WEALTH_I5, ItemID.RING_OF_WEALTH_I4, ItemID.RING_OF_WEALTH_I3, ItemID.RING_OF_WEALTH_I2, ItemID.RING_OF_WEALTH_I1}),
	VARROCK_GE("Varrock Teleport, Grand Exchange (DKR)", "Varrock Teleport (Grand Exchange option, spell or tab), then walk to fairy ring DKR",
		new int[]{}),
	SKILLS_FARMING("Skills necklace, Farming Guild (CIR)", "Skills necklace -> Farming Guild, then walk to fairy ring CIR",
		new int[]{ItemID.JEWL_NECKLACE_OF_SKILLS_1, ItemID.JEWL_NECKLACE_OF_SKILLS_2, ItemID.JEWL_NECKLACE_OF_SKILLS_3, ItemID.JEWL_NECKLACE_OF_SKILLS_4, ItemID.JEWL_NECKLACE_OF_SKILLS_5, ItemID.JEWL_NECKLACE_OF_SKILLS_6}),
	FARMING_CAPE("Farming cape (CIR)", "Farming cape teleport, then walk to fairy ring CIR",
		new int[]{ItemID.SKILLCAPE_FARMING, ItemID.SKILLCAPE_FARMING_TRIMMED}),
	SLAYER_RING("Slayer ring (CKS)", "Slayer ring -> Slayer Tower, then walk to fairy ring CKS",
		new int[]{ItemID.SLAYER_RING_8, ItemID.SLAYER_RING_7, ItemID.SLAYER_RING_6, ItemID.SLAYER_RING_5, ItemID.SLAYER_RING_4, ItemID.SLAYER_RING_3, ItemID.SLAYER_RING_2, ItemID.SLAYER_RING_1}),
	ECTOPHIAL("Ectophial (ALQ)", "Ectophial, then walk to fairy ring ALQ",
		new int[]{ItemID.ECTOPHIAL}),
	XERICS_TALISMAN("Xeric's talisman (AKR)", "Xeric's talisman -> Xeric's Glade, then walk to fairy ring AKR",
		new int[]{ItemID.XERIC_TALISMAN});

	private final String label;
	private final String instruction;
	private final int[] itemIds;

	FairyRingStart(String label, String instruction, int[] itemIds)
	{
		this.label = label;
		this.instruction = instruction;
		this.itemIds = itemIds;
	}

	/**
	 * What to do to get to a fairy ring, or null for Auto.
	 */
	String getInstruction()
	{
		return instruction;
	}

	/**
	 * The items that do it (a spell's tablet counts too), or null if none are needed.
	 */
	int[] getItemIds()
	{
		return itemIds;
	}

	@Override
	public String toString()
	{
		return label;
	}
}
