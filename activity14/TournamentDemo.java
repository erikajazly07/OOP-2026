package activity14;
import java.util.Collections;

public class TournamentDemo {
    public static void main(String[] args) {
        // 1. Create a tournament for Athletes
        Tournament<Athlete> rpsTournament = new Tournament<>();

        // 2. Add athletes with different scores
        Athlete a1 = new Athlete("Erika", 95);
        Athlete a2 = new Athlete("Johnny", 80);
        Athlete a3 = new Athlete("Alice", 95); // Tied score with Erika

        a1.addTrophy("Gold Medal");
        
        rpsTournament.addParticipant(a1);
        rpsTournament.addParticipant(a2);
        rpsTournament.addParticipant(a3);

        // 3. Sort the athletes using Comparable logic (Score then Name)
        Collections.sort(rpsTournament.getParticipants());
        System.out.println("--- Sorted Participants ---");
        rpsTournament.showAll();

        // 4. Demonstrate Deep Copy (Cloning)
        System.out.println("\n--- Deep Copy Demo ---");
        Athlete clonedAthlete = a1.clone();
        clonedAthlete.addTrophy("New Trophy"); // Add to clone only

        System.out.println("Original " + a1.toString());
        System.out.println("Cloned   " + clonedAthlete.toString());

        // 5. Test static and default methods from Competitor
        System.out.println("\n--- Interface Features Demo ---");
        a1.reportStatus(); // Default method
        boolean valid = Competitor.isValidScore(105); // Static method
        System.out.println("Is 105 a valid score? " + valid);
    }
}