package simulator;

import model.Team;
import java.util.List;

public interface Simulator {
    void simulateMatch(Team home, Team away);
    List<Team> getStandings();
}
