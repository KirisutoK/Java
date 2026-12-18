// Creation Date: December 17, 2026. at 10:56 PM
// Last Modified: December 17, 2026. at 11:05 PM

public enum Priority {
    //==========CONSTANTS==========\\ NOTE: EACH CONSTANT IS A FIXED OBJECT. WITH A FIELD, THE FORMAT IS `CONSTANT(VALUE)`
    LOW(72, "Self-Service"),
    MEDIUM(24, "Support Tier 1"),
    HIGH(8, "Support Tier 2"),
    URGENT(1, "On-Call Engineer");

    // VARIABLE FOR THE CONSTANTS
    private final int responseTime;
    private final String team;

    //==========CONSTRUCTOR==========\\ NOTE: TO ADD A VALUE FOR THE CONSTANT WHICH IS A FIXED OBJECT (NO NEED TO CALL CONSTRUCTOR BECAUSE IT AUTOMATICALLY RUNS DUE TO THE ENUM PROPERTY)
    Priority(int responseTime, String team) {
        this.responseTime = responseTime;
        this.team = team;
    }

    //==========GETTERS==========\\
    public int getResponseTime() {
        return responseTime;
    }
    public String getTeam() {
        return team;
    }
}
