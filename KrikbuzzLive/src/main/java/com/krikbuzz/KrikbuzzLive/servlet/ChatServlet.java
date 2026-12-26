
package com.krikbuzz.KrikbuzzLive.servlet;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import com.krikbuzz.KrikbuzzLive.dao.ChatDAO;
import com.krikbuzz.KrikbuzzLive.service.AIService;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/api/chat/*")
public class ChatServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private final ChatDAO chatDAO = new ChatDAO();
	private final AIService aiService = new AIService();
	private final Gson gson = new Gson();

	private static final ConcurrentHashMap<Integer, ConcurrentLinkedDeque<Long>> LIMITS = new ConcurrentHashMap<>();

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {

		response.setContentType("application/json");

		Object user = request.getAttribute("userId");

		if (user == null) {
			response.setStatus(401);
			response.getWriter().write("{\"error\":\"Login required\"}");
			return;
		}

		int userId = Integer.parseInt(user.toString());

		String path = request.getPathInfo();

		if (path == null || path.length() <= 1) {
			response.setStatus(400);
			return;
		}

		String matchId = path.substring(1);

		JsonObject body = JsonParser.parseReader(request.getReader()).getAsJsonObject();

		String message = body.get("text").getAsString();

		if (message == null || message.trim().isEmpty() || message.length() > 500) {

			response.setStatus(400);
			response.getWriter().write("{\"error\":\"Invalid message\"}");
			return;
		}

		long now = System.currentTimeMillis();

		ConcurrentLinkedDeque<Long> times = LIMITS.computeIfAbsent(userId, key -> new ConcurrentLinkedDeque<>());

		synchronized (times) {

			while (!times.isEmpty() && now - times.peekFirst() >= 10000) {

				times.pollFirst();
			}

			if (times.size() >= 5) {

				response.setStatus(429);

				response.getWriter().write("{\"error\":\"Message limit reached\"}");

				return;
			}

			times.addLast(now);
		}

		if (!aiService.moderateMessage(message)) {

			response.setStatus(422);

			response.getWriter().write("{\"error\":\"Message not allowed\"}");

			return;
		}

		boolean saved = chatDAO.saveMessage(userId, matchId, message);

		if (saved) {

			response.getWriter().write("{\"message\":\"Chat message saved\"}");

		} else {

			response.setStatus(500);

			response.getWriter().write("{\"error\":\"Could not save message\"}");
		}
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

		String path = request.getPathInfo();

		if (path == null || path.length() <= 1) {
			response.setStatus(400);
			return;
		}

		String matchId = path.substring(1);

		response.setContentType("application/json");

		response.getWriter().write(gson.toJson(chatDAO.getMessages(matchId)));
	}
}
