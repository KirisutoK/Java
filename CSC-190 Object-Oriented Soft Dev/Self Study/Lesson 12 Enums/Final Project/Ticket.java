// Creation Date: December 20, 2026. at 2:23 AM
// Last Modified: December 20, 2026. at  4:43 PM

import Enums.Category;
import Enums.Priority;
import Enums.Status;

public class Ticket {
    //=======VARIABLES=======//
    private int id;
    private String title;
    private Priority priority;
    private Category category;
    private Status status;

    //=======CONSTRUCTOR=======// NOTE: IN ORDER TO USE THIS FILES WE NEED A CONSTRUCTOR TO CREATE INSTANCES FROM OTHER FILES
    public Ticket(int id, String title, Priority priority, Category category) {
        this.id = id;
        this.title = title;
        this.priority = priority;
        this.category = category;
        status = Status.OPEN; // a new ticket will always start with OPEN
    }

    //==========GETTERS==========\\ NOTE: TO ACCESS THE PRIVATE VARIABLES AND USE IT TO OTHER FILES
    public Priority getPriority() {
        return priority;
    }
    public Category getCategory() {
        return category;
    }
    public Status getStatus() {
        return status;
    }

    //==========SETTERS==========\\ NOTE: CHANGES THE VARIABLES ON THIS FILE
    public boolean changeStatus(Status s) {
        if (s == null) {
            System.out.println("[FAILED] (" + id + ") Status: " + status.name() + " -> null");
            return false;
        }

        if (status.canMoveTo(s)) {
            System.out.println("[SUCCESS] (" + id + ") Status: " + status.name() + " -> " + s.name());
            status = s;
            return true;
        }

        System.out.println("[FAILED] (" + id + ") Status: " + status.name() + " -> " + s.name());
        return false;
    }

    //===========METHODS===========\\ NOTE: THIS ARE THE SPECIFIC PROCESS IN ORDER TO MEET THE DESIRED RESULTS
    public void printTicket() {
        System.out.println("TITLE: " + title + " (#" + id + ")");
        System.out.println("PRIORITY: " + priority + " (" + priority.getResponseTime() + "h)");
        System.out.println("CATEGORY: " + category + " (" + category.getTeam() + ")");
        System.out.println("STATUS: " + status);
        System.out.println();
    }


    // ================================================== OTHER CLASSES ================================================== \\
}


// id, title, Priority, Category, Status