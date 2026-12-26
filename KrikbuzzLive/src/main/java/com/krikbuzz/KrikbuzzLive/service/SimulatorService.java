
package com.krikbuzz.KrikbuzzLive.service;

import java.util.Random;

public class SimulatorService {

	private static final Random random = new Random();

	public static String generateBall() {

		int runs = random.nextInt(7);

		int wickets = random.nextInt(10) == 0 ? 1 : 0;

		String result;

		if (wickets == 1) {
			result = "WICKET";
		} else {
			result = runs + " RUNS";
		}

		return result;
	}
}
