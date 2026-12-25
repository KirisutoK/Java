// Creation Date: December 24, 2026. at 1:50 PM
// Last Modified: December 25, 2026. at  2:50 PM

import java.util.*;
import java.util.function.*;

public class main {
    // =========================== CLASS VARIABLES =========================== \\

    // =========================== MAIN =========================== \\
    public static void main(String[] args) {
        // CLAUDE LISTS
        List<String> fixed = List.of("a", "b");
        List<String> names = new ArrayList<>(List.of(" alex", "maria ", "", "leo", "  ", "priya"));
        List<String> ids = List.of("101", "205", "42");

        // LAMBDAS WITH COLLECTIONS
        // STEP 1
        try {
            fixed.removeIf(n -> n.length() <= 3); // TRIED USING METHOD REFERENCES BUT COULDNT FIGURE IT OUT
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot modify: UnsupportedOperationException");
        }

        // STEP 2
        System.out.println(names);
        names.replaceAll(String::trim);
        System.out.println(names);

        // STEP 3
        names.removeIf(String::isEmpty);
        System.out.println(names);

        // STEP 4
        names.replaceAll(String::toUpperCase);
        System.out.println(names);

        // STEP 5
        names.forEach(System.out::println); // NOTES:  OBJECT :: METHOD

        // STEP 6
        Function<String, Integer> length = String::length;
        System.out.println(length.apply("PRIYA"));

        // STEP 7
        // NOTE: CHANGED HOW THE WAY MINE WORKS BECAUSE THE DESIGN CLAUDE GAVE ME PISSED ME OFF
        Function<List<String>, Integer> parse = ArrS -> {
            int total = 0;
            for (String s: ArrS) {
                total += Integer.parseInt(s);
            }

            return total;
            
            // or use Claude return: int total = ids.stream().mapToInt(Integer::parseInt).sum();
        };
        System.out.println(parse.apply(ids));

        // STEP 8
        // NOTE: I PERSONALLY THINK YOU CAN MAKE YOUR LIFE EASIER JUST BY CREATING A VARIABLE...
        Supplier<List<String>> listMaker = ArrayList::new;
        List<String> longNames = listMaker.get();

        // STEP 9
        names.forEach(name -> {
            if (name.length() > 3) {
                longNames.add(name);
            }
        });
        System.out.println(longNames);

        // STEP 10
        Map<String, Integer> ticketCounts = new LinkedHashMap<>();
        ticketCounts.put("ALEX", 3);
        ticketCounts.put("MARIA", 5);
        ticketCounts.put("LEO", 1);

        ticketCounts.forEach((name, value) -> System.out.println(name+": "+value+" tickets") );


        
    }

    // =========================== METHODS =========================== \\
}
