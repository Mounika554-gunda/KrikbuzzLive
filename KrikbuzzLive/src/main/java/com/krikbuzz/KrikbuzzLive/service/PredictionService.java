
package com.krikbuzz.KrikbuzzLive.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.krikbuzz.KrikbuzzLive.config.DBConnection;

public class PredictionService {

	public void settleOver(String matchId, int innings, int overNumber) {

		String sql = "SELECT COALESCE(SUM(runs + extras), 0) " + "FROM balls " + "WHERE match_id = ? "
				+ "AND innings = ? " + "AND over_number = ?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, matchId);
			ps.setInt(2, innings);
			ps.setInt(3, overNumber);

			int totalRuns = 0;

			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					totalRuns = rs.getInt(1);
				}
			}

			String actualBucket = getBucket(totalRuns);

			String update = "UPDATE predictions " + "SET points = CASE " + "WHEN bucket = ? THEN 10 " + "WHEN "
					+ "(bucket = '0-5' AND ? = '6-10') " + "OR (bucket = '6-10' AND " + "(? = '0-5' OR ? = '11+')) "
					+ "OR (bucket = '11+' AND ? = '6-10') " + "THEN 3 ELSE 0 END " + "WHERE match_id = ? "
					+ "AND innings = ? " + "AND over_number = ?";

			try (PreparedStatement updatePs = con.prepareStatement(update)) {

				updatePs.setString(1, actualBucket);
				updatePs.setString(2, actualBucket);
				updatePs.setString(3, actualBucket);
				updatePs.setString(4, actualBucket);
				updatePs.setString(5, actualBucket);
				updatePs.setString(6, matchId);
				updatePs.setInt(7, innings);
				updatePs.setInt(8, overNumber);

				updatePs.executeUpdate();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String getBucket(int runs) {

		if (runs <= 5) {
			return "0-5";
		}

		if (runs <= 10) {
			return "6-10";
		}

		return "11+";
	}
}
