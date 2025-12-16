package cli;

import simulator.LeagueSimulator;
import java.util.Scanner;

public class CLI {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LeagueSimulator simulator = new LeagueSimulator();
        
        while (true) {
            System.out.println("\nCommands: LoadTeams, Simulate, Standings, Exit");
            System.out.print("> ");
            String command = scanner.nextLine().trim();
            
            try {
                switch (command) {
                    case "LoadTeams":
                        simulator.loadTeams("data/teams.csv");
                        System.out.println("Teams loaded successfully!");
                        break;
                    case "Simulate":
                        simulator.simulateFixtures("data/fixtures.csv");
                        simulator.saveResults("data/results.txt");
                        System.out.println("Fixtures simulated! Check results.txt");
                        break;
                    case "Standings":
                        simulator.saveStandings("data/standings.csv");
                        System.out.println("Standings saved to standings.csv!");
                        break;
                    case "Exit":
                        scanner.close();
                        return;
                    default:
                        System.out.println("Invalid command!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
