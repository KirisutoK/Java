// Creation Date: December 20, 2026. at 2:22 AM
// Last Modified: December 20, 2026. at  4:33 PM

import Enums.Category;
import Enums.Priority;
import Enums.Status;

import java.util.EnumMap;

public class main {
    // =========================== CLASS VARIABLES =========================== \\

    // =========================== MAIN =========================== \\
    public static void main(String[] args) {
        Ticket T01 = new Ticket(101, "Printer jammed", Priority.LOW, Category.HARDWARE);
        Ticket T02 = new Ticket(102, "Wi-Fi down in library", Priority.URGENT, Category.NETWORK);
        Ticket T03 = new Ticket(103, "Forgot password", Priority.MEDIUM, Category.ACCOUNT);
        Ticket T04 = new Ticket(104, "Excel keeps crashing", Priority.HIGH, Category.SOFTWARE);

        Ticket[] Tickets = {T01, T02, T03, T04};

        // NEW TICKETS (ALL START AS OPEN)
        System.out.println("========== NEW TICKETS ==========");
        printAllTicketInformation(Tickets);

        // VALID MOVES
        System.out.println("========== UPDATING TICKETS ==========");
        T02.changeStatus(Status.IN_PROGRESS);   // OPEN -> IN_PROGRESS
        T02.changeStatus(Status.RESOLVED);      // IN_PROGRESS -> RESOLVED
        T02.changeStatus(Status.CLOSED);        // RESOLVED -> CLOSED

        T04.changeStatus(Status.IN_PROGRESS);   // OPEN -> IN_PROGRESS

        T03.changeStatus(Status.IN_PROGRESS);   // OPEN -> IN_PROGRESS
        T03.changeStatus(Status.RESOLVED);      // IN_PROGRESS -> RESOLVED

        // INVALID MOVES (MUST BE REFUSED)
        T01.changeStatus(Status.CLOSED);        // OPEN -> CLOSED (not allowed)
        T02.changeStatus(Status.OPEN);          // CLOSED -> OPEN (CLOSED is final)
        System.out.println();

        // ONE TICKET THAT WAS REFUSED, TO SHOW IT KEPT ITS OLD STATUS
        System.out.println("========== TICKET 101 AFTER REFUSED MOVE ==========");
        printTicketInformation(T01);

        // ALL TICKETS AFTER THE UPDATES
        System.out.println("========== ALL TICKETS ==========");
        printAllTicketInformation(Tickets);

        // COUNTS
        System.out.println("========== TICKETS PER STATUS ==========");
        printTicketStatusesCount(Tickets);
        System.out.println();

        System.out.println("========== TICKETS PER PRIORITY ==========");
        printTicketPrioritiesCount(Tickets);
        System.out.println();

        System.out.println("========== TICKETS PER CATEGORY ==========");
        printTicketCategoriesCount(Tickets);
    }

    // =========================== METHODS =========================== \\
    public static void printTicketStatusesCount(Ticket[] tickets) {
        // GET ALL THE TICKET STATUS
        Status[] statuses = new Status[tickets.length];
        for (int i = 0; i <statuses.length; i++) {
            statuses[i] = tickets[i].getStatus();
        }

        // DISTRIBUTE STATUS
        EnumMap<Status, Integer> enumMap01 = new EnumMap<>(Status.class);
        for (Status s : statuses) { // counting
            enumMap01.put(s, enumMap01.getOrDefault(s, 0) + 1); // getOrDefault() gets the current count, or 0 if not counted yet
        }

        // PRINT
        System.out.println("OPEN: "+enumMap01.getOrDefault(Status.OPEN, 0));
        System.out.println("IN_PROGRESS: "+enumMap01.getOrDefault(Status.IN_PROGRESS, 0));
        System.out.println("RESOLVED: "+enumMap01.getOrDefault(Status.RESOLVED, 0));
        System.out.println("CLOSED: "+enumMap01.getOrDefault(Status.CLOSED, 0));
    }
    public static void printTicketCategoriesCount(Ticket[] tickets) {
        // GET ALL THE TICKET CATEGORIES
        Category[] categories = new Category[tickets.length];
        for (int i = 0; i < categories.length; i++) {
            categories[i] = tickets[i].getCategory();
        }

        // DISTRIBUTE CATEGORIES
        EnumMap<Category, Integer> enumMap01 = new EnumMap<>(Category.class);
        for (Category c : categories) { // counting
            enumMap01.put(c, enumMap01.getOrDefault(c, 0) + 1); // getOrDefault() gets the current count, or 0 if not counted yet
        }

        // PRINT
        System.out.println("HARDWARE: " + enumMap01.getOrDefault(Category.HARDWARE, 0));
        System.out.println("SOFTWARE: " + enumMap01.getOrDefault(Category.SOFTWARE, 0));
        System.out.println("NETWORK: " + enumMap01.getOrDefault(Category.NETWORK, 0));
        System.out.println("ACCOUNT: " + enumMap01.getOrDefault(Category.ACCOUNT, 0));
    }
    public static void printTicketPrioritiesCount(Ticket[] tickets) {
        // GET ALL THE TICKET PRIORITIES
        Priority[] priorities = new Priority[tickets.length];
        for (int i = 0; i < priorities.length; i++) {
            priorities[i] = tickets[i].getPriority();
        }

        // DISTRIBUTE PRIORITIES
        EnumMap<Priority, Integer> enumMap01 = new EnumMap<>(Priority.class);
        for (Priority p : priorities) { // counting
            enumMap01.put(p, enumMap01.getOrDefault(p, 0) + 1); // getOrDefault() gets the current count, or 0 if not counted yet
        }

        // PRINT
        for (Priority p : Priority.values()) {
            System.out.println(p + ": " + enumMap01.getOrDefault(p, 0));
        }
    }
    public static void printTicketInformation(Ticket t) {
        t.printTicket();
    }
    public static void printAllTicketInformation(Ticket[] tickets) {
        for (Ticket t: tickets) {
            t.printTicket();
            System.out.println();
        }
    }

}
