// Creation Date: December 17, 2026. at 3:41 PM
// Last Modified: December 17, 2026. at  7:13 PM

public class main {
    // =========================== CLASS VARIABLES =========================== \\

    // =========================== MAIN =========================== \\
    public static void main(String[] args) {
        printPriorityTypes();
        System.out.println("HIGH -> "+enumPriorityConstantToString("HIGH"));
        System.out.println("urgent -> "+enumPriorityConstantToString("urgent"));
        System.out.println("critical -> "+enumPriorityConstantToString("critical"));
        comparePriority(Priority.HIGH, Priority.LOW);
        isEscalated(Priority.LOW);
        isEscalated(Priority.HIGH);
    }

    // =========================== METHODS =========================== \\
    static void printPriorityTypes() {
        Priority[] prioritiesType = Priority.values();
        for (Priority p : prioritiesType) {
            System.out.println("["+p.ordinal()+"] "+p.name());
        }
    }

    static String enumPriorityConstantToString(String s) {
        try {
            return Priority.valueOf(s.toUpperCase()).name();
        } catch (IllegalArgumentException e) {
            return "Invalid priority";        }
    }

    static void comparePriority(Priority p1, Priority p2) {
        System.out.println(p1.name()+" VS "+p2.name()+": "+p1.compareTo(p2));
    }

    static void isEscalated(Priority p) {
        System.out.println(p.name()+" escalated: "+((p == Priority.HIGH || p == Priority.URGENT) ? true : false));
    }
}
