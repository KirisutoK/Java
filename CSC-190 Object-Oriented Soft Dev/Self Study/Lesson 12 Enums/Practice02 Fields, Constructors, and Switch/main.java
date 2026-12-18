// Creation Date: December 17, 2026. at 10:52 PM
// Last Modified: December 17, 2026. at 11:22 PM

public class main {
    // =========================== CLASS VARIABLES =========================== \\

    // =========================== MAIN =========================== \\
    public static void main(String[] args) {
        printAllPriority();
        printAllTicketStatus();

        System.out.println("URGENT after 3 hours, SLA breached: "+isSlaBreached(Priority.URGENT, 3));
        System.out.println("LOW after 3 hours, SLA breached: "+isSlaBreached(Priority.LOW, 3));
    }

    static boolean isSlaBreached(Priority p, int hourWaited) {
        return hourWaited > p.getResponseTime();
    }
    static String describe(TicketStatus s) {
        return s.getMessage();
        // CLAUDE WANTED US TO USE THE SWITCH FOR THIS, BUT IT'S KIND OF UNNECESSARY WHEN WE CAN JUST CALL A METHOD TO GET THE PARAMETERS MESSAGE.
    }

    // =========================== METHODS =========================== \\
    static void printAllPriority() {
        for (Priority p:Priority.values()) {
            System.out.println(p.name()+": <"+p.getResponseTime()+">h | <"+p.getTeam()+">");
        }
    }
    static void printAllTicketStatus() {
        for (TicketStatus s:TicketStatus.values()) {
            System.out.println(s.name()+": "+s.getMessage());
        }
    }
}
