
package com.krikbuzz.KrikbuzzLive.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

import com.krikbuzz.KrikbuzzLive.config.DBConnection;

public class ChatDAO {

	public boolean saveMessage(int userId, String matchId, String message) {

		String sql = "INSERT INTO chat_messages " + "(user_id, match_id, message) " + "VALUES (?, ?, ?)";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, userId);
			ps.setString(2, matchId);
			ps.setString(3, message);

			return ps.executeUpdate() == 1;

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public List<Map<String, Object>> getMessages(String matchId) {

		List<Map<String, Object>> messages = new ArrayList<>();

		String sql = "SELECT u.name, c.message, c.created_at " + "FROM chat_messages c "
				+ "JOIN users u ON c.user_id = u.id " + "WHERE c.match_id = ? " + "ORDER BY c.id DESC LIMIT 50";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, matchId);

			try (ResultSet rs = ps.executeQuery()) {

				while (rs.next()) {

					Map<String, Object> row = new HashMap<>();

					row.put("name", rs.getString("name"));
					row.put("message", rs.getString("message"));
					row.put("createdAt", rs.getTimestamp("created_at"));

					messages.add(row);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return messages;
	}
}
