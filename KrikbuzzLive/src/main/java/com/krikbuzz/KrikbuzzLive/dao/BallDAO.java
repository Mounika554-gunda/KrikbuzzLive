
package com.krikbuzz.KrikbuzzLive.dao;

import java.sql.*;
import java.util.*;

import com.krikbuzz.KrikbuzzLive.config.DBConnection;
import com.krikbuzz.KrikbuzzLive.model.Ball;

public class BallDAO {

	public List<Ball> getBalls(String matchId, long since) {

		List<Ball> list = new ArrayList<>();

		String sql = """
				SELECT * FROM balls
				WHERE match_id=? AND seq>?
				ORDER BY seq ASC
				""";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, matchId);
			ps.setLong(2, since);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				Ball b = new Ball();

				b.setSeq(rs.getLong("seq"));
				b.setInnings(rs.getInt("innings"));
				b.setOver(rs.getInt("over_number"));
				b.setBall(rs.getInt("ball_number"));
				b.setBatsman(rs.getString("batsman"));
				b.setBowler(rs.getString("bowler"));
				b.setRuns(rs.getInt("runs"));
				b.setExtras(rs.getInt("extras"));
				b.setWickets(rs.getInt("wickets"));
				b.setLegalBall(rs.getBoolean("legal_ball"));
				b.setDismissalType(rs.getString("dismissal_type"));
				b.setCommentary(rs.getString("commentary"));

				list.add(b);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	public long getLastSequence(String matchId) {

		String sql = """
				SELECT COALESCE(MAX(seq),0)
				FROM balls WHERE match_id=?
				""";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, matchId);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				return rs.getLong(1);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return 0;
	}
}
