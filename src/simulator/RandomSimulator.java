package simulator;

import model.Team;
import java.util.*;
import java.util.stream.Collectors;

public class RandomSimulator implements Simulator {
    private Map<Team, Integer> teamPoints = new HashMap<>();
    private Map<Team, Integer> teamGF = new HashMap<>();
    private Map<Team, Integer> teamGA = new HashMap<>();
    
    @Override
    public void simulateMatch(Team home, Team away) {
        Random rand = new Random();
        int homeGoals = rand.nextInt(6); // 0-5 goals
        int awayGoals = rand.nextInt(6);
        
        // Update home team
        updateStats(home, homeGoals, awayGoals);
        // Update away team  
        updateStats(away, awayGoals, homeGoals);
    }
    
    private void updateStats(Team team, int goalsFor, int goalsAgainst) {
        team.addGoalsFor(goalsFor);
        team.addGoalsAgainst(goalsAgainst);
        
        if (goalsFor > goalsAgainst) {
            team.addPoints(3);
        } else if (goalsFor == goalsAgainst) {
            team.addPoints(1);
        }
    }
    
    @Override
    public List<Team> getStandings() {
        return teamPoints.keySet().stream()
            .sorted((t1, t2) -> {
                int pointsCmp = Integer.compare(t2.getPoints(), t1.getPoints());
                if (pointsCmp != 0) return pointsCmp;
                
                int gdCmp = Integer.compare(t2.getGoalDifference(), t1.getGoalDifference());
                if (gdCmp != 0) return gdCmp;
                
                return Integer.compare(t2.getGoalsFor(), t1.getGoalsFor());
            })
            .collect(Collectors.toList());
    }
}
