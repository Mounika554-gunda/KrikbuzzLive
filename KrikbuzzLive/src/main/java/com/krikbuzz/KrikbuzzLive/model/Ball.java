
package com.krikbuzz.KrikbuzzLive.model;

public class Ball {

	private long seq;
	private int innings;
	private int over;
	private int ball;
	private String batsman;
	private String bowler;
	private int runs;
	private int extras;
	private int wickets;
	private boolean legalBall;
	private String dismissalType;
	private String commentary;

	public long getSeq() {
		return seq;
	}

	public int getInnings() {
		return innings;
	}

	public int getOver() {
		return over;
	}

	public int getBall() {
		return ball;
	}

	public String getBatsman() {
		return batsman;
	}

	public String getBowler() {
		return bowler;
	}

	public int getRuns() {
		return runs;
	}

	public int getExtras() {
		return extras;
	}

	public int getWickets() {
		return wickets;
	}

	public boolean isLegalBall() {
		return legalBall;
	}

	public String getDismissalType() {
		return dismissalType;
	}

	public String getCommentary() {
		return commentary;
	}

	public void setSeq(long seq) {
		this.seq = seq;
	}

	public void setInnings(int innings) {
		this.innings = innings;
	}

	public void setOver(int over) {
		this.over = over;
	}

	public void setBall(int ball) {
		this.ball = ball;
	}

	public void setBatsman(String batsman) {
		this.batsman = batsman;
	}

	public void setBowler(String bowler) {
		this.bowler = bowler;
	}

	public void setRuns(int runs) {
		this.runs = runs;
	}

	public void setExtras(int extras) {
		this.extras = extras;
	}

	public void setWickets(int wickets) {
		this.wickets = wickets;
	}

	public void setLegalBall(boolean legalBall) {
		this.legalBall = legalBall;
	}

	public void setDismissalType(String type) {
		this.dismissalType = type;
	}

	public void setCommentary(String commentary) {
		this.commentary = commentary;
	}
}
