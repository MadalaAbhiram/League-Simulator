package model;

public class Team {
    private String name;
    private int points;
    private int goalsFor;
    private int goalsAgainst;
    
    public Team(String name) {
        this.name = name;
        this.points = 0;
        this.goalsFor = 0;
        this.goalsAgainst = 0;
    }
    
    // Getters and setters
    public String getName() { return name; }
    public int getPoints() { return points; }
    public void addPoints(int points) { this.points += points; }
    public int getGoalsFor() { return goalsFor; }
    public void addGoalsFor(int goals) { this.goalsFor += goals; }
    public int getGoalsAgainst() { return goalsAgainst; }
    public void addGoalsAgainst(int goals) { this.goalsAgainst += goals; }
    public int getGoalDifference() { return goalsFor - goalsAgainst; }
}
