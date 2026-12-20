// Creation Date: December 20, 2026. at 12:57 AM
// Last Modified: December 20, 2026. at  2:04 AM

public class main {
    // =========================== CLASS VARIABLES =========================== \\

    // =========================== MAIN =========================== \\
    public static void main(String[] args) {
        String[] Ticket01 = {"OPEN", "IN_PROGRESS", "RESOLVED", "CLOSED"};
        String[] Ticket02 = {"OPEN", "RESOLVED"};
        String[] Ticket03 = {"OPEN", "IN_PROGRESS", "RESOLVED", "IN_PROGRESS", "RESOLVED", "CLOSED"};
        String[] Ticket04 = {"open", "in_progress", "Closed"};
        String[] Ticket05 = {"OPEN", "IN_PROGRESS", "DONE"};
        String[] Ticket06 = {"IN_PROGRESS"};
        String[] Ticket07 = {"OPEN", "IN_PROGRESS", "RESOLVED", "CLOSED", "OPEN"};
        String[] Ticket08 = {"OPEN"};
        String[] Ticket09 = {"IN_PROGRESS", "RESOLVED"};
        String[] Ticket10 = {"DONE", "OPEN"};

        String[][] Tickets = {
                Ticket01,
                Ticket02,
                Ticket03,
                Ticket04,
                Ticket05,
                Ticket06,
                Ticket07,
                Ticket08,
                Ticket09,
                Ticket10
        };

        for (int i = 0; i < Tickets.length; i++) {
            System.out.println(((i < 10)?"Ticket0"+(i+1):"Ticket"+(i+1))+": "+validTicketHistory(Tickets[i]));
        }
    }

    // =========================== METHODS =========================== \\
    public static int validTicketHistory(String[] events) {
        // FIRST CHECK
        try {
            Status First = Status.valueOf(events[0].toUpperCase());
            if (First != Status.OPEN) {
                return 0;
            }
        } catch (IllegalArgumentException e) {
            return 0;
        }

        // CHECK THE REST OF THE HISTORY
        for (int i = 0; i < events.length-1; i++) {
            try {
                // CHECK EACH PAIR ARE CORRECT
                if (!(Status.valueOf(events[i].toUpperCase()).canMoveTo(Status.valueOf(events[i + 1].toUpperCase())))) {
                    return i + 1;
                }
            } catch (IllegalArgumentException e) {
                return i+1;
            }
        }

        return -1;
    }
}
