package activity14;

import java.util.ArrayList;

// Athlete class implements the Competitor interface and standard Java interfaces
public class Athlete implements Competitor, Comparable<Athlete>, Cloneable {
    private String name;
    private int score;
    private ArrayList<String> trophies; // List of trophy names

    public Athlete(String name, int score) {
        this.name = name;
        this.score = score;
        this.trophies = new ArrayList<>();
    }

    public void addTrophy(String trophyName) {
        this.trophies.add(trophyName);
    }

    @Override
    public void playMatch() {
        System.out.println(name + " is playing a match.");
    }

    // Sorting logic: Sort by score descending. If scores are tied, sort by name alphabetically.
    @Override
    public int compareTo(Athlete other) {
        if (this.score != other.score) {
            return Integer.compare(other.score, this.score); // Descending score
        }
        return this.name.compareTo(other.name); // Alphabetical name
    }

    // Deep Copy: Ensures that cloning an athlete creates a separate trophy list
    @Override
    public Athlete clone() {
        try {
            Athlete cloned =  (Athlete) super.clone();
            // Create a new ArrayList so the original and clone don't share the same list
            cloned.trophies = new ArrayList<>(this.trophies);
            return cloned;
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }

    @Override
    public String toString() {
        return "Athlete: " + name + " | Score: " + score + " | Trophies: " + trophies;
    }
}