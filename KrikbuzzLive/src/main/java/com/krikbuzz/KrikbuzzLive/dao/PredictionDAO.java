
package com.krikbuzz.KrikbuzzLive.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.krikbuzz.KrikbuzzLive.config.DBConnection;

public class PredictionDAO {

	public boolean savePrediction(int userId, String matchId, int innings, int over, String bucket) {

		String sql = "INSERT INTO predictions " + "(user_id, match_id, innings, over_number, bucket) "
				+ "VALUES (?, ?, ?, ?, ?)";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, userId);
			ps.setString(2, matchId);
			ps.setInt(3, innings);
			ps.setInt(4, over);
			ps.setString(5, bucket);

			return ps.executeUpdate() == 1;

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public List<Map<String, Object>> getLeaderboard(String matchId) {

		List<Map<String, Object>> leaderboard = new ArrayList<>();

		String sql = "SELECT u.name, SUM(p.points) AS total_points " + "FROM predictions p "
				+ "JOIN users u ON p.user_id = u.id " + "WHERE p.match_id = ? " + "GROUP BY u.id, u.name "
				+ "ORDER BY total_points DESC";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, matchId);

			try (ResultSet rs = ps.executeQuery()) {

				while (rs.next()) {

					Map<String, Object> row = new HashMap<>();

					row.put("name", rs.getString("name"));
					row.put("points", rs.getInt("total_points"));

					leaderboard.add(row);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return leaderboard;
	}
}
