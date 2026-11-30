package com.farmrunhelper;

/**
 * Where the Hespori fight goes in a run: it gets a trip of its own, at the start or the end.
 */
public enum HesporiPlacement
{
	START("Start of run"),
	END("End of run");

	private final String label;

	HesporiPlacement(String label)
	{
		this.label = label;
	}

	@Override
	public String toString()
	{
		return label;
	}
}
