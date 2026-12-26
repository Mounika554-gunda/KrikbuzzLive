
package com.krikbuzz.KrikbuzzLive.model;

public class Match {

	private String id;
	private String team1;
	private String team2;
	private String status;

	public Match() {
	}

	public Match(String id, String team1, String team2, String status) {
		this.id = id;
		this.team1 = team1;
		this.team2 = team2;
		this.status = status;
	}

	public String getId() {
		return id;
	}

	public String getTeam1() {
		return team1;
	}

	public String getTeam2() {
		return team2;
	}

	public String getStatus() {
		return status;
	}

	public void setId(String id) {
		this.id = id;
	}

	public void setTeam1(String team1) {
		this.team1 = team1;
	}

	public void setTeam2(String team2) {
		this.team2 = team2;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}
