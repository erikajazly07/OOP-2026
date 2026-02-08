package activity3;

import java.time.format.DateTimeFormatter;

public class MissionControl {
    public static void main(String[] args) {
        // 1. Create SecretAgent instance
        SecretAgent agent = new SecretAgent("007", "James Bond", 5);

        // 2. Print initial status
        DateTimeFormatter dtFormatter = DateTimeFormatter.ofPattern("MMMM dd, yyyy HH:mm:ss");
        System.out.println("=== INITIAL AGENT STATUS ===");
        System.out.println("Agent ID: " + agent.getAgentId());
        System.out.println("Codename: " + agent.getCodeName());
        System.out.println("Clearance Level: " + agent.getClearanceLevel());
        System.out.println("On Mission: " + agent.isOnMission());
        System.out.println("Last Mission Completion: " + (agent.getLastMissionCompletionTime() != null ? agent.getLastMissionCompletionTime().format(dtFormatter) : "Never"));
        System.out.println();

        // 3. Create Mission object
        Mission mission = new Mission();

        // 4. Display mission briefing
        mission.displayMissionBriefing();
        System.out.println();

        // 5. Decision logic
        System.out.println("=== MISSION ASSIGNMENT CHECK ===");
        if (agent.getClearanceLevel() >= mission.getDifficulty()) {
            agent.startMission();
            System.out.println("Agent " + agent.getAgentId() + " is cleared for mission.");
        } else {
            System.out.println("Agent " + agent.getAgentId() + "'s clearance is too low for this mission.");
            return; // Exit if not cleared
        }
        System.out.println();

        // 6. Print updated status
        System.out.println("=== UPDATED AGENT STATUS (ON MISSION) ===");
        System.out.println("On Mission: " + agent.isOnMission());
        System.out.println();

        // 7. Simulate time passing and complete mission
        try {
            System.out.println("Simulating mission execution...");
            Thread.sleep(2000); // Simulate time delay
        } catch (InterruptedException e) {
            System.out.println("Mission simulation interrupted.");
        }
        agent.completeMission();
        System.out.println("Mission completed!");
        System.out.println();

        // 8. Print final status
        System.out.println("=== FINAL AGENT STATUS ===");
        System.out.println("On Mission: " + agent.isOnMission());
        System.out.println("Last Mission Completion: " + agent.getLastMissionCompletionTime().format(dtFormatter));
    }
}