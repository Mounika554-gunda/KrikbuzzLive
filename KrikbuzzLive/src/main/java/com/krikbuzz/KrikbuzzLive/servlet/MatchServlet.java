
package com.krikbuzz.KrikbuzzLive.servlet;

import java.io.IOException;
import java.util.*;

import com.google.gson.Gson;
import com.krikbuzz.KrikbuzzLive.dao.BallDAO;
import com.krikbuzz.KrikbuzzLive.dao.MatchDAO;
import com.krikbuzz.KrikbuzzLive.model.Ball;
import com.krikbuzz.KrikbuzzLive.model.Match;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/api/matches/*")
public class MatchServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private final Gson gson = new Gson();
	private final MatchDAO matchDAO = new MatchDAO();
	private final BallDAO ballDAO = new BallDAO();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");

		String path = request.getPathInfo();

		if (path == null || path.equals("/")) {

			response.getWriter().write(gson.toJson(matchDAO.getAllMatches()));

			return;
		}

		String[] parts = path.split("/");

		if (parts.length == 3 && parts[2].equals("balls")) {

			String matchId = parts[1];

			if (matchDAO.getMatch(matchId) == null) {
				response.sendError(404, "Match not found");
				return;
			}

			long since = 0;

			try {
				String value = request.getParameter("since");

				if (value != null) {
					since = Long.parseLong(value);
				}

				if (since < 0) {
					response.sendError(400, "Invalid sequence");
					return;
				}

			} catch (NumberFormatException e) {
				response.sendError(400, "Invalid sequence");
				return;
			}

			Map<String, Object> result = new HashMap<>();

			result.put("balls", ballDAO.getBalls(matchId, since));

			response.getWriter().write(gson.toJson(result));

			return;
		}

		response.sendError(404);
	}
}
