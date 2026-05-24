package activity3;

import java.time.LocalDateTime;

public class SecretAgent {
    private String agentId;
    private String codeName;
    private int clearanceLevel;
    private boolean isOnMission;
    private LocalDateTime lastMissionCompletionTime;

     // Constructor
    public SecretAgent(String agentId, String codename, int clearanceLevel) {
        this.agentId = agentId;
        this.codeName = codename;
        this.clearanceLevel = (clearanceLevel >= 1 && clearanceLevel <= 5) ? clearanceLevel : 1;
        this.isOnMission = false;
        this.lastMissionCompletionTime = null;
    }

    // Getters
    public String getAgentId() {
        return agentId;
    }

    public String getCodeName() {
        return codeName;
    }

    public int getClearanceLevel() {
        return clearanceLevel;
    }

    public boolean isOnMission() {
        return isOnMission;
    }

    public LocalDateTime getLastMissionCompletionTime() {
        return lastMissionCompletionTime;
    }

    // Setters with validation
    public void setCodename(String newCodename) {
        this.codeName = newCodename;
    }

    public void setClearanceLevel(int level) {
        if (level >= 1 && level <= 5) {
            this.clearanceLevel = level;
        } else {
            System.out.println("Invalid clearance level.");
        }
    }

    // methods 
    public void startMission() {
        this.isOnMission = true;
    }

    public void completeMission() {
        this.isOnMission = false;
        this.lastMissionCompletionTime = LocalDateTime.now();
    }
}
