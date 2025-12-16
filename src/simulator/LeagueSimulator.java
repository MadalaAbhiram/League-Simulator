package simulator;

import model.Team;
import exception.InvalidFixtureException;
import java.io.*;
import java.util.*;

public class LeagueSimulator {
    private Map<String, Team> teams = new HashMap<>();
    private Simulator simulator;
    private List<String> results = new ArrayList<>();
    
    public LeagueSimulator() {
        this.simulator = new RandomSimulator();
    }
    
    public void loadTeams(String filePath) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String teamName = line.trim();
                if (!teamName.isEmpty()) {
                    teams.put(teamName, new Team(teamName));
                }
            }
        }
    }
    
    public void simulateFixtures(String fixturesPath) throws IOException, InvalidFixtureException {
        try (BufferedReader br = new BufferedReader(new FileReader(fixturesPath))) {
            String line;
            br.readLine(); // Skip header
            while ((line = br.readLine()) != null) {
                String[] fixture = line.split(",");
                String home = fixture[0].trim();
                String away = fixture[1].trim();
                
                if (!teams.containsKey(home) || !teams.containsKey(away)) {
                    throw new InvalidFixtureException("Invalid teams: " + home + " vs " + away);
                }
                
                Team homeTeam = teams.get(home);
                Team awayTeam = teams.get(away);
                
                simulator.simulateMatch(homeTeam, awayTeam);
                
                results.add(home + " " + homeTeam.getGoalsFor() + "-" + 
                           awayTeam.getGoalsFor() + " " + away);
            }
        }
    }
    
    public void saveStandings(String outputPath) throws IOException {
        List<Team> standings = simulator.getStandings();
        try (PrintWriter pw = new PrintWriter(new FileWriter(outputPath))) {
            pw.println("Team,Points,GF,GA,GD");
            for (Team team : standings) {
                pw.printf("%s,%d,%d,%d,%d%n",
                    team.getName(),
                    team.getPoints(),
                    team.getGoalsFor(),
                    team.getGoalsAgainst(),
                    team.getGoalDifference());
            }
        }
    }
    
    public void saveResults(String outputPath) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(outputPath))) {
            for (String result : results) {
                pw.println(result);
            }
        }
    }
}
