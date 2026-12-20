package Enums;

// Creation Date: December 20, 2026. at 2:23 AM
// Last Modified: December 20, 2026. at  4:10 PM

public enum Category {
    //==========CONSTANTS==========\\ NOTE: EACH CONSTANT IS A FIXED OBJECT. WITH A FIELD, THE FORMAT IS `CONSTANT(VALUE)`
    HARDWARE("Desktop Support"),
    SOFTWARE("App Support"),
    NETWORK("Network Team"),
    ACCOUNT("Identity Team");

    // VARIABLE/METHODS FOR THE CONSTANTS
    private final String team;
    
    //==========CONSTRUCTOR==========\\ NOTE: TO ADD A VALUE FOR THE CONSTANT WHICH IS A FIXED OBJECT (NO NEED TO CALL CONSTRUCTOR BECAUSE IT AUTOMATICALLY RUNS DUE TO THE ENUM PROPERTY)
    Category(String team) {
        this.team = team;
    }


    //==========GETTERS==========\\
    public String getTeam() {
        return team;
    }
}
