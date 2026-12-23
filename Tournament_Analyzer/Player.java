// package Tournament_Analyzer;

public class Player {
    int playerId;
    String playerName;
    String teamName;
    String role;
    int matchesPlayed;
    int runsScored;
    int wicketsTaken;

    public Player(int playerId, String playerName, String teamName, String role, int matchesPlayed, int runsScored,
            int wicketsTaken) {
        this.playerId = playerId;
        this.playerName = playerName;
        this.teamName = teamName;
        this.role = role;
        this.matchesPlayed = matchesPlayed;
        this.runsScored = runsScored;
        this.wicketsTaken = wicketsTaken;
    }

    @Override
    public String toString() {
        return "Player [playerId=" + playerId + ", playerName=" + playerName + ", teamName=" + teamName + ", role="
                + role + ", matchesPlayed=" + matchesPlayed + ", runsScored=" + runsScored + ", wicketsTaken="
                + wicketsTaken + "]";
    }
}
