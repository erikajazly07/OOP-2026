package midtermproject;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n========================================");
        System.out.println("          *ROCK PAPER SCISSORS*         ");
        System.out.println("========================================");
        System.out.print("Enter Player 1 Name: ");
        Player p1 = new Player(sc.nextLine());
        System.out.print("Enter Player 2 Name: ");
        Player p2 = new Player(sc.nextLine());

        GameServer server = new GameServer(p1, p2);

        for (int i = 1; i <= 10; i++) {
            System.out.println("\n-------- ROUND " + i + " --------");
            p1.setMove(pickMove(sc, p1.getName()));
            p2.setMove(pickMove(sc, p2.getName()));
            server.checkWinner();
        }

        server.saveMatchResult(); // Record this game's winner
        server.showLeaderboard(); // Show everyone's total wins
        
        sc.close();
    }

    public static GameMove pickMove(Scanner sc, String name) {
        System.out.print(name + " (0:Rock, 1:Paper, 2:Scissors): ");
        int choice = sc.nextInt();
        if (choice == 0) return new Rock();
        if (choice == 1) return new Paper();
        return new Scissors();
    }
}