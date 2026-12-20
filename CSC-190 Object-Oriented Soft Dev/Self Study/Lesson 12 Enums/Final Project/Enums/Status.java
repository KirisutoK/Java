package Enums;

// Creation Date: December 20, 2026. at 2:23 AM
// Last Modified: December 20, 2026. at  4:05 PM

public enum Status {
    //==========CONSTANTS==========\\ NOTE: EACH CONSTANT IS A FIXED OBJECT. WITH A FIELD, THE FORMAT IS `CONSTANT(VALUE)`
    OPEN {public boolean canMoveTo(Status s) {return s.equals(Status.IN_PROGRESS);}},
    IN_PROGRESS {public boolean canMoveTo(Status s) {return s.equals(Status.RESOLVED);}},
    RESOLVED {public boolean canMoveTo(Status s) {return s.equals(Status.CLOSED) || s.equals(Status.IN_PROGRESS);}},
    CLOSED {public boolean canMoveTo(Status s) {return false;}};

    // VARIABLE/METHODS FOR THE CONSTANTS
    public abstract boolean canMoveTo(Status s);

    //==========CONSTRUCTOR==========\\ NOTE: TO ADD A VALUE FOR THE CONSTANT WHICH IS A FIXED OBJECT (NO NEED TO CALL CONSTRUCTOR BECAUSE IT AUTOMATICALLY RUNS DUE TO THE ENUM PROPERTY)

    //==========GETTERS==========\\
}
