package activity3;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class Mission {
    // Private fields
    private String missionTarget;
    private LocalDate missionDeadline;
    private int difficulty;

    public Mission() {
        Random random = new Random();
        
        // Random mission target
        String[] targets = {"Retrieve stolen data", "Infiltrate enemy base", "Rescue hostage", "Disable weapon system", "Gather intelligence"};
        this.missionTarget = targets[random.nextInt(targets.length)];
        
        // Random difficulty 1-10
        this.difficulty = random.nextInt(10) + 1;
        
        // Random deadline (7-30 days from now)
        int daysToAdd = random.nextInt(24) + 7;
        this.missionDeadline = LocalDate.now().plusDays(daysToAdd);
    }

    // Getters
    public String getMissionTarget() {
        return missionTarget;
    }

    public LocalDate getMissionDeadline() {
        return missionDeadline;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public void displayMissionBriefing() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM dd, yyyy");
        System.out.println("* MISSION BRIEFING *");
        System.out.println("Target: " + missionTarget);
        System.out.println("Difficulty: " + difficulty);
        System.out.println("Deadline: " + missionDeadline.format(formatter));
    }
}
