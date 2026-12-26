
package com.krikbuzz.KrikbuzzLive.servlet;

import java.io.IOException;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import com.krikbuzz.KrikbuzzLive.dao.MatchDAO;
import com.krikbuzz.KrikbuzzLive.model.Match;
import com.krikbuzz.KrikbuzzLive.service.AIService;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/api/ask/*")
public class AskMatchServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private final MatchDAO matchDAO = new MatchDAO();

	private final AIService aiService = new AIService();

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {

		response.setContentType("application/json");

		String path = request.getPathInfo();

		if (path == null || path.length() <= 1) {
			response.setStatus(400);
			return;
		}

		String matchId = path.substring(1);

		Match match = matchDAO.getMatch(matchId);

		if (match == null) {
			response.setStatus(404);
			response.getWriter().write("{\"error\":\"Match not found\"}");
			return;
		}

		JsonObject body = JsonParser.parseReader(request.getReader()).getAsJsonObject();

		String question = body.get("question").getAsString();

		String answer = aiService.answerQuestion(question, match.getTeam1(), match.getTeam2(), match.getStatus());

		JsonObject result = new JsonObject();

		result.addProperty("answer", answer);

		response.getWriter().write(result.toString());
	}
}
