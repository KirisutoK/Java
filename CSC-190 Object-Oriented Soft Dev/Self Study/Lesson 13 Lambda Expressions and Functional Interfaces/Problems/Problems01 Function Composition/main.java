// Creation Date: December 25, 2026. at 2:51 PM
// Last Modified: December 25, 2026. at  3:23 PM

import java.util.List;
import java.util.function.Function;

public class main {
    // =========================== CLASS VARIABLES =========================== \\

    // =========================== MAIN =========================== \\
    public static void main(String[] args) {
        // CLAUDE EXMAPLES
        List<Function<Integer, Integer>> example1 = List.of(x -> x + 1, x -> x * x, x -> 2 * x);
        List<Function<Integer, Integer>> example2 = List.of(x -> 10 * x, x -> 10 * x, x -> 10 * x);
        List<Function<Integer, Integer>> example3 = List.of();
        List<Function<Integer, Integer>> example4 = List.of(x -> x - 3, x -> x * 2);

        //MY SOLUTIONS
        System.out.println(compose(example1).apply(4));    // 65
        System.out.println(compose(example2).apply(1));    // 1000
        System.out.println(compose(example3).apply(42));   // 42
        System.out.println(compose(example4).apply(5));    // 7

        // FOLLOW UP QUESTION
        Function<Integer, Integer> minus3 = x -> x - 3;
        Function<Integer, Integer> times2 = x -> x * 2;
        Function<Integer, Integer> both = minus3.compose(times2);   // minus3(times2(x))
        System.out.println(both.apply(5));

    }

    // =========================== METHODS =========================== \\
    public static Function<Integer, Integer> compose(List<Function<Integer, Integer>> functions) {
        return x -> {
            // FROM RIGHT TO LEFT
            for (int i = functions.size()-1; i >= 0; i--) {
                // RUN THIS FUNCTION
                x = functions.get(i).apply(x);
            }
            return x;
        };
    }
}
