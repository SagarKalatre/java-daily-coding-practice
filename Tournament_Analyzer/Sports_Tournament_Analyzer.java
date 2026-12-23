// package Tournament_Analyzer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;


public class Sports_Tournament_Analyzer {
    public static void main(String[] args) {
        ArrayList<Player> players = new ArrayList<>();

        players.add(new Player(101, "Rohit", "India", "Batsman", 10, 520, 0));
        players.add(new Player(102, "Virat", "India", "Batsman", 10, 450, 2));
        players.add(new Player(103, "Jadeja", "India", "All-Rounder", 9, 280, 18));
        players.add(new Player(104, "Bumrah", "India", "Bowler", 8, 40, 22));

        players.add(new Player(105, "Root", "England", "Batsman", 10, 480, 0));
        players.add(new Player(106, "Buttler", "England", "Batsman", 10, 390, 0));
        players.add(new Player(107, "Archer", "England", "Bowler", 9, 25, 16));

        players.add(new Player(108, "Warner", "Australia", "Batsman", 10, 410, 0));
        players.add(new Player(109, "Maxwell", "Australia", "All-Rounder", 9, 320, 8));
        players.add(new Player(110, "Starc", "Australia", "Bowler", 10, 30, 20));

        // 1. Display all player details.
        System.out.println("\nDisplay all player details.");
        for (Player plr : players) {
            System.out.println(plr);
        }
        

        // 2. Store player names and their runs in a HashMap.
        HashMap<String, Integer> nameRun = new HashMap<>();
        for (Player plr : players) {
            nameRun.put(plr.playerName, plr.runsScored);
        }

        System.out.println("\nStore player names and their runs");
        for (Map.Entry<String, Integer> entry : nameRun.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        

        // 3. Display players who scored more than 300 runs.
        System.out.println("\nDisplay players who scored more than 300 runs.");
        for (Player plr : players) {
            if (plr.runsScored > 300) {
                System.out.println(plr);
            }
        }
        

        // 4. Calculate the total runs scored by all players.
        int totalRunScore = 0;
        for (Player plr : players) {
            totalRunScore += plr.runsScored;
        }
        System.out.println("\nTotal runs scored by all players are : " + totalRunScore);
        

        // 5. Find the player with the highest runs.
        int highestRunPlayer = Integer.MIN_VALUE;
        String nameOfHighRunPlr = "";

        for (Player plr : players) {
            if (plr.runsScored > highestRunPlayer) {
                highestRunPlayer = plr.runsScored;
                nameOfHighRunPlr = plr.playerName;
            }
        }

        System.out.println("\nHighest Run Scored Player : " + nameOfHighRunPlr);
        System.out.println("Highest Score is : " + highestRunPlayer);
        

        // 6. Count players in each team using a HashMap.
        HashMap<String, Integer> playerTeam = new HashMap<>();
        for (Player plr : players) {
            playerTeam.put(plr.teamName, playerTeam.getOrDefault(plr.teamName, 0) + 1);
        }

        System.out.println("\nPlayers of each team");
        for (Map.Entry<String, Integer> entry : playerTeam.entrySet()) {
            System.out.println("Team Name : " + entry.getKey() + ", Player Count : " + entry.getValue());
        }

        
        // 7. Calculate total runs scored by each team.
        HashMap<String, Integer> runScored = new HashMap<>();
        for (Player plr : players) {
            runScored.put(plr.teamName, runScored.getOrDefault(plr.teamName, 0) + plr.runsScored);
        }

        System.out.println("\nTotal runs scored by each team.");
        for (Map.Entry<String, Integer> entry : runScored.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        

        // 8. Find the team with the highest total runs.
        int highestTotalRun = Integer.MIN_VALUE;
        String teamName = "";

        for (Map.Entry<String, Integer> entry : runScored.entrySet()) {
            if (entry.getValue() > highestTotalRun) {
                highestTotalRun = entry.getValue();
                teamName = entry.getKey();
            }
        }
        System.out.println("\nHighest Total Run team - " + teamName + " Total Run : " + highestTotalRun);

        
        // 9. Find unique player roles using a HashSet and display their count.
        HashSet<String> unique = new HashSet<>();
        for (Player plr : players) {
            unique.add(plr.role);
        }
        System.out.println("\nPlayer roles : " + unique);
        System.out.println("Count : " + unique.size());
        
        
        // 10. Sort players by runs in descending order and display the top 3 players.
        players.sort(new Comparator<Player>() {
            public int compare(Player p1, Player p2) {
                return Integer.compare(p2.runsScored, p1.runsScored);
            }
        });

        System.out.println();
        int count = 0;
        for (Player plr : players) {
            if (count < 3) {
                System.out.println(plr);
                count++;
            }
        }
        

        // 11. Find the player with the highest wickets.
        int highestWicket = Integer.MIN_VALUE;
        String playerName = "";
        for (Player plr : players) {
            if (plr.wicketsTaken > highestWicket) {
                highestWicket = plr.wicketsTaken;
                playerName = plr.playerName;
            }
        }
        System.out.println("\nplayer with the highest wickets.");
        System.out.println(playerName + " : " + highestWicket);
        

        // 12. Calculate total wickets taken by all players.
        int totalWicket = 0;
        for (Player plr : players) {
            totalWicket += plr.wicketsTaken;
        }
        System.out.println("\nTotal wickets taken by all players : " + totalWicket);
        

        // 13. Calculate the average runs per match for each player.
        for (Player plr : players) {
            double avgRun = (double) plr.runsScored / plr.matchesPlayed;
            System.out.println(plr.playerName + " : " +avgRun);
        }

        
        // 14. Find the highest wicket-taking player in each team.
        HashMap<String, Player> highestWicketPlayers = new HashMap<>();
        for (Player plr : players) {
            if (!highestWicketPlayers.containsKey(plr.teamName)) {
                highestWicketPlayers.put(plr.teamName, plr);
            } else {
                Player existingPlayer = highestWicketPlayers.get(plr.teamName);

                if (plr.wicketsTaken > existingPlayer.wicketsTaken) {
                    highestWicketPlayers.put(plr.teamName, plr);
                }
            }
        }

        System.out.println("\nHighest wicket-taking player in each team.");

        for (Map.Entry<String, Player> entry : highestWicketPlayers.entrySet()) {
            Player plr = entry.getValue();
            System.out.println(entry.getKey() + " : " + plr.playerName + " : " + plr.wicketsTaken);
        }

        
        // 15. Find the team with the highest combined wickets.
        HashMap<String, Integer> teamWickets = new HashMap<>();
        for (Player plr : players) {
            teamWickets.put(
                plr.teamName, 
                teamWickets.getOrDefault(plr.teamName, 0) + plr.wicketsTaken);
        }

        int highestCombinedWicket = Integer.MIN_VALUE;
        String highTeamName = "";
        for (Map.Entry<String, Integer> entry : teamWickets.entrySet()) {
            if (entry.getValue() > highestCombinedWicket) {
                highestCombinedWicket = entry.getValue();
                highTeamName = entry.getKey();
            }
        }
        System.out.println("\nTeam with the highest combined wickets is : " + highTeamName + " : " + highestCombinedWicket);

    }
}
