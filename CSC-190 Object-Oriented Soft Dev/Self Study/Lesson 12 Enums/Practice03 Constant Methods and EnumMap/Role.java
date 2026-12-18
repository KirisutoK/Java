// Creation Date: December 17, 2026. at 11:27 PM
// Last Modified: December 18, 2026. at 12:21 AM

public enum Role {
    //==========CONSTANTS==========\\ NOTE: EACH CONSTANT IS A FIXED OBJECT. WITH A FIELD, THE FORMAT IS `CONSTANT(VALUE)`
    STUDENT {public boolean canClose(boolean ownTicket, boolean resolved) {return ownTicket && resolved;}},
    TECHNICIAN {public boolean canClose(boolean ownTicket, boolean resolved) {return resolved;}},
    ADMIN {public boolean canClose(boolean ownTicket, boolean resolved) {return true;}};

    // VARIABLE/METHODS FOR THE CONSTANTS
    public abstract boolean canClose(boolean ownTicket, boolean resolved);

    //==========CONSTRUCTOR==========\\ NOTE: TO ADD A VALUE FOR THE CONSTANT WHICH IS A FIXED OBJECT (NO NEED TO CALL CONSTRUCTOR BECAUSE IT AUTOMATICALLY RUNS DUE TO THE ENUM PROPERTY)

    //==========GETTERS==========\\
}
