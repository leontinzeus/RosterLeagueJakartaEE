package org.rosterleague.common;

import java.io.Serial;
import java.io.Serializable;

public class StandingDetails implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private final String teamName;
    private final int matchesPlayed;
    private final int points;

    public StandingDetails(String teamName, int matchesPlayed, int points) {
        this.teamName = teamName;
        this.matchesPlayed = matchesPlayed;
        this.points = points;
    }

    public String getTeamName() {
        return teamName;
    }

    public int getMatchesPlayed() {
        return matchesPlayed;
    }

    public int getPoints() {
        return points;
    }

    @Override
    public String toString() {
        return teamName + " | meciuri jucate: " + matchesPlayed + " | puncte: " + points;
    }
}
