// Creation Date: December 24, 2026. at 1:05 PM
// Last Modified: December 24, 2026. at  1:48 PM

import java.util.List;
import java.util.function.*;

public class main {
    // =========================== CLASS VARIABLES =========================== \\

    // =========================== MAIN =========================== \\
    public static void main(String[] args) {
        // LIST GIVEN BY CLAUDE
        List<String> titles = List.of(
                "URGENT: server down",
                "Printer jammed",
                "Cannot log in to portal",
                "Urgent: Wi-Fi outage in library"
        );

        // ====< BUILT-IN INTERFACES >====
        // 1. Predicate
        Predicate<String> containsUrgent = s -> s.toLowerCase().contains("urgent");

        // 2. Function
        Function<String, Integer> wordCount = s -> {
          String[] words = s.split(" ");
          return words.length;
        };

        // 3. Consumer
        Consumer<String> logger = s -> System.out.println("[LOG] "+s);

        // 4. Supplier
        Supplier<String> defaultTitle = () -> "Untitled Ticket";

        // 5. BiFunction
        BiFunction<Integer, String, String> label = (id, title) -> {return "#"+id+" "+title;};

        // 6. Combination (Mostly only the same interfaces can be combined)
        Predicate<String> isLong = s -> {return s.length() > 20;}; // ===> THIS IS USED TO COMBINE THE containsUrgent Interface.
        Function<String, String> clean = s -> {return s.trim();};

        // PRINTS:
        System.out.println(containsUrgent.test(titles.get(0)));
        System.out.println(containsUrgent.test(titles.get(1)));
        System.out.println(wordCount.apply(titles.get(2)));
        logger.accept(titles.get(1));
        System.out.println(defaultTitle.get());
        System.out.println(label.apply(101, titles.get(0)));
        System.out.println(containsUrgent.and(isLong).test(titles.get(0)));
        System.out.println(containsUrgent.and(isLong).test(titles.get(3)));
        System.out.println(containsUrgent.negate().test(titles.get(1)));
        System.out.println(clean.andThen(s -> s.toUpperCase()).apply("            "+titles.get(1)));
        System.out.println(countMatching(titles, containsUrgent));
        System.out.println(countMatching(titles, containsUrgent.negate()));
        System.out.println(countMatching(titles, isLong));
    }

    // =========================== METHODS =========================== \\
    public static int countMatching(List<String> titles, Predicate<String> rule) {
        int i = 0;
        for (String s:titles) {
            if (rule.test(s)) { // boolean true is default
                i++;
            }
        }

        return i;
    }
}
