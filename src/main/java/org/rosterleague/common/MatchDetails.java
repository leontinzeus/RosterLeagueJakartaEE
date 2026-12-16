package org.rosterleague.common;

import java.io.Serial;
import java.io.Serializable;

public class MatchDetails implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private final String id;
    private final String homeTeamName;
    private final String awayTeamName;
    private final int homeScore;
    private final int awayScore;

    public MatchDetails(String id, String homeTeamName, String awayTeamName, int homeScore, int awayScore) {
        this.id = id;
        this.homeTeamName = homeTeamName;
        this.awayTeamName = awayTeamName;
        this.homeScore = homeScore;
        this.awayScore = awayScore;
    }

    public String getId() {
        return id;
    }

    public String getHomeTeamName() {
        return homeTeamName;
    }

    public String getAwayTeamName() {
        return awayTeamName;
    }

    public int getHomeScore() {
        return homeScore;
    }

    public int getAwayScore() {
        return awayScore;
    }

    @Override
    public String toString() {
        return id + " " + homeTeamName + " " + homeScore + " - " + awayScore + " " + awayTeamName;
    }
}
