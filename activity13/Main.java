package activity13;

public class Main {
    public static void main(String[] args) {
        // --- A. String Repository (Simple Type) ---
        Repository<String> guestRepo = new Repository<>();
        guestRepo.add("Alice");
        guestRepo.add("Bob");
        guestRepo.add("Charlie");
        
        System.out.println("--- Guest Names Repository ---");
        System.out.println("Total count of guests: " + guestRepo.size());

        // --- B. The "Refactor" Challenge (Complex Type) ---
        Repository<GameMatch> matchHistory = new Repository<>();
        
        // Adding match instances to the repository
        matchHistory.add(new GameMatch("Erika", "Johnny", "Erika", "9-1"));
        matchHistory.add(new GameMatch("Player 1", "Player 2", "Player 2", "0-10"));

        // Retrieve one instance by index and wrap it in a Result<T> object
        GameMatch latestMatch = matchHistory.get(0);
        Result<GameMatch> result = new Result<>(
            latestMatch, 
            "Load Successful", 
            true
        );

        // Call result.display() to show final output
        System.out.println("\n--- Match History Retrieval ---");
        result.display();
    }
}