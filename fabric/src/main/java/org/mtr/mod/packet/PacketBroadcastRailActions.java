package org.mtr.mod.packet;

import org.mtr.libraries.it.unimi.dsi.fastutil.objects.ObjectArrayList;
import org.mtr.mapping.registry.PacketHandler;
import org.mtr.mapping.tool.PacketBufferReceiver;
import org.mtr.mapping.tool.PacketBufferSender;
import org.mtr.mod.data.RailAction;

public final class PacketBroadcastRailActions extends PacketHandler {

	private final ObjectArrayList<RailAction> railActions;
	private final ObjectArrayList<RailActionSummary> summaries;

	public PacketBroadcastRailActions(PacketBufferReceiver packetBufferReceiver) {
		railActions = new ObjectArrayList<>();
		summaries = new ObjectArrayList<>();
		final int actionCount = packetBufferReceiver.readInt();
		for (int i = 0; i < actionCount; i++) {
			summaries.add(new RailActionSummary(packetBufferReceiver.readLong(), packetBufferReceiver.readString(), packetBufferReceiver.readInt()));
		}
	}

	public PacketBroadcastRailActions(ObjectArrayList<RailAction> railActions) {
		this.railActions = railActions;
		summaries = new ObjectArrayList<>();
	}

	@Override
	public void write(PacketBufferSender packetBufferSender) {
		packetBufferSender.writeInt(railActions.size());
		for (final RailAction railAction : railActions) {
			packetBufferSender.writeLong(railAction.id);
			packetBufferSender.writeString(railAction.getDescription());
			packetBufferSender.writeInt(railAction.getColor());
		}
	}

	@Override
	public void runClient() {
		ClientBridge.get().setRailActions(summaries);
	}
}
