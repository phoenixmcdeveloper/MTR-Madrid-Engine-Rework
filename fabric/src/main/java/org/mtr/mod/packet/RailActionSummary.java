package org.mtr.mod.packet;

public final class RailActionSummary {

	public final long id;
	public final String name;
	public final int color;

	public RailActionSummary(long id, String name, int color) {
		this.id = id;
		this.name = name;
		this.color = color;
	}
}
