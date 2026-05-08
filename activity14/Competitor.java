package activity14;

public interface Competitor {  // This interface defines what every competitor must be able to do
    // Abstract method that must be implemented by concrete classes
    void playMatch();

    // A default method to show the status of any competitor
    default void reportStatus() {
        System.out.println("[Status] Competitor is ready for the next round.");
    }

    // A static method to check if a score is valid (0-100)
    static boolean isValidScore(int score) {
        return score >= 0 && score <= 100;
    }
}