package Enums;

// Creation Date: December 20, 2026. at 2:23 AM
// Last Modified: December 20, 2026. at  4:10 PM

public enum Priority {
    //==========CONSTANTS==========\\ NOTE: EACH CONSTANT IS A FIXED OBJECT. WITH A FIELD, THE FORMAT IS `CONSTANT(VALUE)`
    LOW(72), MEDIUM(24), HIGH(8), URGENT(1);

    // VARIABLE/METHODS FOR THE CONSTANTS
    private final int responseTime;
    
    //==========CONSTRUCTOR==========\\ NOTE: TO ADD A VALUE FOR THE CONSTANT WHICH IS A FIXED OBJECT (NO NEED TO CALL CONSTRUCTOR BECAUSE IT AUTOMATICALLY RUNS DUE TO THE ENUM PROPERTY)
    Priority(int responseTime) {
        this.responseTime = responseTime;
    }


    //==========GETTERS==========\\
    public int getResponseTime() {
        return responseTime;
    }
}
