// Creation Date: December 25, 2026. at 3:26 PM
// Last Modified: December 25, 2026. at  3:53 PM

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiPredicate;

public class main {
    //=======VARIABLES=======//

    //=======CONSTRUCTOR=======// NOTE: IN ORDER TO USE THIS FILES WE NEED A CONSTRUCTOR TO CREATE INSTANCES FROM OTHER FILES

    //==========GETTERS==========\\ NOTE: TO ACCESS THE PRIVATE VARIABLES AND USE IT TO OTHER FILES

    //==========SETTERS==========\\ NOTE: CHANGES THE VARIABLES ON THIS FILE

    //===========METHODS===========\\ NOTE: THIS ARE THE SPECIFIC PROCESS IN ORDER TO MEET THE DESIRED RESULTS


    // ================================================== OTHER CLASSES ================================================== \\
    public static int[] filter(int[] arr, BiPredicate<Integer, Integer> fn) {
        List<Integer> Filtered = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (fn.test(arr[i], i)) {
                Filtered.add(arr[i]);
            }
        }

        int[] Results = new int[Filtered.size()];
        for (int i = 0; i < Filtered.size(); i++) {
            Results[i] = Filtered.get(i);
        }

        return Results;
    }
}
