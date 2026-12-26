
package com.krikbuzz.KrikbuzzLive.dao;

import java.sql.*;
import java.util.*;

import com.krikbuzz.KrikbuzzLive.config.DBConnection;
import com.krikbuzz.KrikbuzzLive.model.Match;

public class MatchDAO {

	public List<Match> getAllMatches() {

		List<Match> matches = new ArrayList<>();

		String sql = "SELECT * FROM matches";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {

				matches.add(new Match(rs.getString("id"), rs.getString("team1"), rs.getString("team2"),
						rs.getString("status")));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return matches;
	}

	public Match getMatch(String id) {

		String sql = "SELECT * FROM matches WHERE id=?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, id);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				return new Match(rs.getString("id"), rs.getString("team1"), rs.getString("team2"),
						rs.getString("status"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return null;
	}
}
