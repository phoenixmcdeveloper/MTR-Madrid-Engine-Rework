package org.mtr.mod.packet;

/** El cliente registra aquí su implementación al arrancar. En un servidor dedicado queda vacío. */
public final class ClientBridge {

	private static ClientHandler handler;

	public static void register(ClientHandler newHandler) {
		handler = newHandler;
	}

	public static ClientHandler get() {
		if (handler == null) {
			throw new IllegalStateException("No hay cliente registrado");
		}
		return handler;
	}
}
