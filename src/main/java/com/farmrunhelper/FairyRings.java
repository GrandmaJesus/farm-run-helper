package com.farmrunhelper;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.runelite.api.coords.WorldPoint;

/**
 * The fairy rings on the surface, to point you to the nearest one (from the Shortest Path plugin's data).
 */
final class FairyRings
{
	static final class Ring
	{
		final String code;
		final String place;
		final WorldPoint point;

		Ring(String code, String place, WorldPoint point)
		{
			this.code = code;
			this.place = place;
			this.point = point;
		}
	}

	private static final List<Ring> RINGS = new ArrayList<>();

	private static void ring(String code, String place, int x, int y, int z)
	{
		RINGS.add(new Ring(code, place, new WorldPoint(x, y, z)));
	}

	static
	{
		ring("AIQ", "Mudskipper Point", 2996, 3114, 0);
		ring("AIR", "South-east of Ardougne", 2700, 3247, 0);
		ring("AIS", "Auburn Valley", 1429, 3324, 0);
		ring("AJR", "Slayer cave SE of Rellekka", 2780, 3613, 0);
		ring("AJP", "Avium Savannah", 1651, 3010, 0);
		ring("AJS", "Penguins near Miscellania", 2500, 3896, 0);
		ring("AKP", "Necropolis", 3284, 2706, 0);
		ring("AKQ", "Piscatoris Hunter area", 2319, 3619, 0);
		ring("AKS", "Feldip Hunter area", 2571, 2956, 0);
		ring("AKR", "Hosidius Vinery", 1826, 3540, 0);
		ring("ALP", "Lighthouse", 2503, 3636, 0);
		ring("ALQ", "Haunted Woods east of Canifis", 3597, 3495, 0);
		ring("ALS", "McGrubor's Wood", 2644, 3495, 0);
		ring("BIP", "South-west of Mort Myre", 3410, 3324, 0);
		ring("BIQ", "Near Kalphite Hive", 3251, 3095, 0);
		ring("BIS", "Ardougne Zoo unicorns", 2635, 3266, 0);
		ring("BJS", "Near Zul-Andra", 2150, 3070, 0);
		ring("BJP", "Isle of Souls", 2264, 2976, 0);
		ring("BKP", "South of Castle Wars", 2385, 3035, 0);
		ring("BKR", "Mort Myre south of Canifis", 3469, 3431, 0);
		ring("BLR", "Legends' Guild", 2740, 3351, 0);
		ring("BLS", "South of Mount Quidamortem", 1295, 3493, 0);
		ring("CIP", "Miscellania", 2513, 3884, 0);
		ring("CIQ", "North-west of Yanille", 2528, 3127, 0);
		ring("CIR", "South of Mount Karuulm", 1302, 3762, 0);
		ring("CIS", "Arceuus Library", 1639, 3868, 0);
		ring("CJQ", "The Great Conch", 3178, 2447, 0);
		ring("CJR", "Sinclair Mansion", 2705, 3576, 0);
		ring("CKQ", "Aldarin", 1359, 2941, 0);
		ring("CKR", "South of Tai Bwo Wannai", 2801, 3003, 0);
		ring("CKS", "Canifis", 3447, 3470, 0);
		ring("CLP", "Draynor Island", 3082, 3206, 0);
		ring("CLR", "Ape Atoll", 2740, 2738, 0);
		ring("CLS", "Hazelmere's home", 2682, 3081, 0);
		ring("DIS", "Wizard's Tower", 3108, 3149, 0);
		ring("DJP", "Tower of Life", 2658, 3230, 0);
		ring("DJR", "Chasm of Fire", 1455, 3658, 0);
		ring("DKR", "Edgeville", 3129, 3496, 0);
		ring("DKP", "Gnome Glider", 2900, 3111, 0);
		ring("DKS", "Polar Hunter area", 2744, 3719, 0);
		ring("DLQ", "North of Nardah", 3423, 3016, 0);
		ring("DLR", "Poison Waste south of Isafdar", 2213, 3099, 0);
	}

	private FairyRings()
	{
	}

	static List<Ring> all()
	{
		return Collections.unmodifiableList(RINGS);
	}

	/**
	 * The fairy ring nearest to a spot as the crow flies, or null if none is within the given distance.
	 */
	static Ring nearest(WorldPoint from, int within)
	{
		Ring best = null;
		for (Ring ring : RINGS)
		{
			if (ring.point.getPlane() == from.getPlane() && ring.point.distanceTo2D(from) <= within
				&& (best == null || ring.point.distanceTo2D(from) < best.point.distanceTo2D(from)))
			{
				best = ring;
			}
		}
		return best;
	}
}
