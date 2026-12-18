// Creation Date: December 17, 2026. at 11:09 PM
// Last Modified: December 17, 2026. at 11:12 PM

public enum TicketStatus {
    //==========CONSTANTS==========\\ NOTE: EACH CONSTANT IS A FIXED OBJECT. WITH A FIELD, THE FORMAT IS `CONSTANT(VALUE)`
    OPEN("Waiting for a technician"),
    IN_PROGRESS("A technician is working on it"),
    RESOLVED("Waiting for user confirmation"),
    CLOSED("Ticket Closed");

    // VARIABLE FOR THE CONSTANTS
    private final String message;

    //==========CONSTRUCTOR==========\\ NOTE: TO ADD A VALUE FOR THE CONSTANT WHICH IS A FIXED OBJECT (NO NEED TO CALL CONSTRUCTOR BECAUSE IT AUTOMATICALLY RUNS DUE TO THE ENUM PROPERTY)
    TicketStatus(String message) {
        this.message = message;
    }

    //==========GETTERS==========\\
    public String getMessage() {
        return message;
    }
}
