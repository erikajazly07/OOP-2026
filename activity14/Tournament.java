package activity14;

import java.util.ArrayList;

public class Tournament<T> {
    // A list to hold the participants of the tournament
    private ArrayList<T> participants = new ArrayList<>();

    // Method to add a new participant to the list
    public void addParticipant(T participant) {
        participants.add(participant);
    }

    // Method to show every participant currently in the tournament
    public void showAll() {
        for (T p : participants) {
            System.out.println(p.toString());
        }
    }

    // Getter for the list to allow sorting in the main method
    public ArrayList<T> getParticipants() {
        return participants;
    }
}
