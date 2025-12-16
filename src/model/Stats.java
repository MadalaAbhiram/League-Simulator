package model;

public class Stats {
    private int played;
    private int wins;
    private int draws;
    private int losses;
    private int goalsFor;
    private int goalsAgainst;
    
    public Stats() {
        this.played = 0;
        this.wins = 0;
        this.draws = 0;
        this.losses = 0;
        this.goalsFor = 0;
        this.goalsAgainst = 0;
    }
    
    // All getters/setters and update methods
    public void update(int homeGoals, int awayGoals, boolean isHome) {
        played++;
        if (homeGoals > awayGoals) {
            if (isHome) wins++; else losses++;
        } else if (homeGoals < awayGoals) {
            if (isHome) losses++; else wins++;
        } else {
            draws++;
        }
        goalsFor += isHome ? homeGoals : awayGoals;
        goalsAgainst += isHome ? awayGoals : homeGoals;
    }
    
    // Getters
    public int getPoints() { return wins * 3 + draws; }
    public int getGoalDifference() { return goalsFor - goalsAgainst; }
    // ... other getters
}
