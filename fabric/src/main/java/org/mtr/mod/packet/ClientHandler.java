package org.mtr.mod.packet;

import org.mtr.core.data.Rail;
import org.mtr.core.data.TransportMode;
import org.mtr.core.serializer.JsonReader;
import org.mtr.libraries.it.unimi.dsi.fastutil.objects.ObjectArrayList;
import org.mtr.mapping.holder.BlockPos;

/** Acciones que el código común pide al cliente. No debe referenciar clases de cliente. */
public interface ClientHandler {

	void receiveData(JsonReader jsonReader);

	void deleteData(JsonReader jsonReader);

	void updateData(JsonReader jsonReader);

	void updateVehiclesAndLifts(JsonReader jsonReader);

	void setRouteIdHasDisabledAnnouncements(long routeId, boolean isDisabled);

	void setRailActions(ObjectArrayList<RailActionSummary> summaries);

	void updateRail(Rail rail);

	void openDashboardScreen(JsonReader jsonReader, TransportMode transportMode, PacketOpenDashboardScreen.ScreenType screenType, long id);

	void openBlockEntityScreen(BlockPos blockPos);

	void openLiftCustomizationScreen(BlockPos blockPos);

	void openPIDSConfigScreen(BlockPos blockPos, int maxArrivals);

	void openRailShapeModifierScreen(String railId);

	void openTicketMachineScreen(int balance);
}
