package midtermproject;

import java.io.*;
import java.util.Scanner;
import java.util.ArrayList;

public class GameServer {
    private Player p1;
    private Player p2;
    private final String FILE_NAME = "history.txt"; 

    public GameServer(Player p1, Player p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    // The server decides who wins the round, not the Main class.
    public void checkWinner() {
        int result = p1.getMove().compare(p2.getMove());
        if (result == 1) {
            p1.addPoint();
            System.out.println(p1.getName() + " wins the round!");
        } else if (result == -1) {
            p2.addPoint();
            System.out.println(p2.getName() + " wins the round!");
        } else {
            System.out.println("It's a tie!");
        }
    }

    // Saving the winner's name to a text file. (persistence)
    public void saveMatchResult() {
        String winner = "";
        if (p1.getScore() > p2.getScore()) winner = p1.getName();
        else if (p2.getScore() > p1.getScore()) winner = p2.getName();

        if (!winner.equals("")) {
            try {
                FileWriter fw = new FileWriter(FILE_NAME, true);
                fw.write(winner + "\n");
                fw.close();
            } catch (Exception e) {
                System.out.println("Error saving results.");
            }
        }
    }

    // THE LEADERBOARD: Added this to update the program
    public void showLeaderboard() {
        System.out.println("\n========================================");
        System.out.println("             MATCH LEADERBOARD          ");
        System.out.println("========================================");
        
        ArrayList<String> allWinners = new ArrayList<>();

        // 1. Read history file into a list
        try {
            File f = new File(FILE_NAME);
            Scanner reader = new Scanner(f);
            while (reader.hasNextLine()) {
                allWinners.add(reader.nextLine());
            }
            reader.close();
        } catch (Exception e) {
            System.out.println("No history found.");
            return;
        }

        // 2. Count wins for each player found in the list
        ArrayList<String> done = new ArrayList<>();
        for (String name : allWinners) {
            if (!done.contains(name)) {
                int count = 0;
                for (String match : allWinners) {
                    if (match.equals(name)) count++;
                }
                System.out.println("PLAYER: " + name + " | TOTAL WINS: " + count);
                done.add(name);
            }
        }
        System.out.println("========================================");
    }
}