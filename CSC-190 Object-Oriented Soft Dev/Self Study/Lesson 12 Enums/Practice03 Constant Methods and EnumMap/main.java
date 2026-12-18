// Creation Date: December 17, 2026. at 11:26 PM
// Last Modified: December 18, 2026. at 12:28 AM

import java.util.Arrays;
import java.util.EnumMap;
import java.util.EnumSet;

public class main {
    // =========================== CLASS VARIABLES =========================== \\

    // =========================== MAIN =========================== \\
    public static void main(String[] args) {
        // PART A
        System.out.println("STUDENT (own, resolved): " + Role.STUDENT.canClose(true, true));
        System.out.println("STUDENT (not own, resolved): " + Role.STUDENT.canClose(false, true));
        System.out.println("TECHNICIAN (not own, resolved): " + Role.TECHNICIAN.canClose(false, true));
        System.out.println("TECHNICIAN (not own, not resolved): " + Role.TECHNICIAN.canClose(false, false));
        System.out.println("ADMIN (not own, not resolved): " + Role.ADMIN.canClose(false, false));

        // PART B
        EnumMap<Priority, Integer> PEM01 = new EnumMap<>(Priority.class);
        Priority[] priorities01 = {Priority.HIGH, Priority.LOW, Priority.HIGH, Priority.URGENT, Priority.MEDIUM, Priority.HIGH, Priority.LOW};

        for (Priority p : priorities01) { // counting
            PEM01.put(p, PEM01.getOrDefault(p, 0) + 1); // getOrDefault() gets the current count, or 0 if not counted yet
        }

        System.out.println("Ticket counts: " + PEM01);
        System.out.println("HIGH tickets: " + PEM01.get(Priority.HIGH));

        EnumSet<Priority> EscalatedPriorities = EnumSet.of(Priority.HIGH, Priority.URGENT);
        System.out.println("Escalated: " + EscalatedPriorities);
        System.out.println("LOW escalated: " + EscalatedPriorities.contains(Priority.LOW));

    }

    // =========================== METHODS =========================== \\
}
