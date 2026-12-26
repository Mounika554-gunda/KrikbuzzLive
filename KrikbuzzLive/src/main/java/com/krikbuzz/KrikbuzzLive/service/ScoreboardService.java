
package com.krikbuzz.KrikbuzzLive.service;

import java.util.*;

import com.krikbuzz.KrikbuzzLive.dao.BallDAO;
import com.krikbuzz.KrikbuzzLive.model.Ball;

public class ScoreboardService {

	private final BallDAO dao = new BallDAO();

	public Map<String, Object> getScore(String matchId) {

		List<Ball> balls = dao.getBalls(matchId, 0);

		int runs = 0;
		int wickets = 0;
		int legalBalls = 0;

		for (Ball ball : balls) {

			runs += ball.getRuns() + ball.getExtras();

			wickets += ball.getWickets();

			if (ball.isLegalBall()) {
				legalBalls++;
			}
		}

		double overs = legalBalls / 6 + (legalBalls % 6) / 10.0;

		double runRate = legalBalls == 0 ? 0 : runs * 6.0 / legalBalls;

		Map<String, Object> score = new HashMap<>();

		score.put("runs", runs);
		score.put("wickets", wickets);
		score.put("overs", overs);
		score.put("legalBalls", legalBalls);
		score.put("runRate", Math.round(runRate * 100.0) / 100.0);

		return score;
	}
}
