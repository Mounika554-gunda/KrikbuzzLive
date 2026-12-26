
package com.krikbuzz.KrikbuzzLive.websocket;

import java.io.IOException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import jakarta.websocket.OnClose;
import jakarta.websocket.OnError;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.ServerEndpoint;

@ServerEndpoint("/ws")
public class MatchSocket {

	private static final Set<Session> clients = ConcurrentHashMap.newKeySet();

	@OnOpen
	public void onOpen(Session session) {

		clients.add(session);

		System.out.println("Client connected: " + session.getId());
	}

	@OnMessage
	public void onMessage(String message, Session session) {

		System.out.println("Received: " + message);
	}

	public static void broadcast(String message) {

		for (Session session : clients) {

			if (session.isOpen()) {

				session.getAsyncRemote().sendText(message);
			}
		}
	}

	@OnClose
	public void onClose(Session session) {

		clients.remove(session);

		System.out.println("Client disconnected");
	}

	@OnError
	public void onError(Session session, Throwable error) {

		System.out.println("WebSocket error: " + error.getMessage());
	}
}
