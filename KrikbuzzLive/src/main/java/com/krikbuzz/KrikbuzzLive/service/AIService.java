
package com.krikbuzz.KrikbuzzLive.service;

import java.util.Locale;

public class AIService {

	public boolean moderateMessage(String message) {

		if (message == null || message.trim().isEmpty()) {
			return false;
		}

		String text = message.toLowerCase(Locale.ROOT);

		String[] blockedWords = { "threaten", "harass", "abusiveword" };

		for (String word : blockedWords) {

			if (text.contains(word)) {
				return false;
			}
		}

		return true;
	}

	public String generateCommentary(String batsman, int runs, int wickets) {

		if (wickets > 0) {
			return batsman + " is out!";
		}

		if (runs == 6) {
			return "Excellent six!";
		}

		if (runs == 4) {
			return "Beautiful boundary!";
		}

		if (runs == 0) {
			return "Dot ball.";
		}

		return batsman + " scores " + runs + " runs.";
	}

	public String answerQuestion(String question, String team1, String team2, String status) {

		if (question == null) {
			return "Please enter a question.";
		}

		String q = question.toLowerCase(Locale.ROOT);

		if (q.contains("team")) {
			return "The match is between " + team1 + " and " + team2 + ".";
		}

		if (q.contains("status")) {
			return "Current match status: " + status;
		}

		return "I can currently answer questions about " + "the teams and match status only.";
	}
}
