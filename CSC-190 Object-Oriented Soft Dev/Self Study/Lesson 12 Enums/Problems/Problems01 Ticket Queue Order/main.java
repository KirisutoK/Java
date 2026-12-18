// Creation Date: December 18, 2026. at 9:45 AM
// Last Modified: December 18, 2026. at 10:28 AM

import java.util.Arrays;

public class main {
    // =========================== CLASS VARIABLES =========================== \\

    // =========================== MAIN =========================== \\
    public static void main(String[] args) {
        Priority[] priorities = {Priority.LOW, Priority.URGENT, Priority.MEDIUM, Priority.HIGH, Priority.HIGH, Priority.URGENT};
        int[] ids = {101, 102, 103, 104, 105, 106};

        Priority[] priorities01 = {Priority.LOW, Priority.LOW, Priority.LOW,};
        int[] ids01 = {1, 2, 3};

        Priority[] priorities02 = {Priority.MEDIUM, Priority.LOW, Priority.URGENT, Priority.MEDIUM};
        int[] ids03 = {5, 9, 2, 8};


        System.out.println(Arrays.toString(queueOrder(ids03, priorities02)));
    }

    // =========================== METHODS =========================== \\
    public static int[] queueOrder(int[] ids, Priority[] priorities) {
        // FIRST SELECTION
        for (int i = 0; i < ids.length-1; i++) {
            // SECOND SELECTION
            for (int j = i+1; j < ids.length; j++) {
                if (priorities[i].compareTo(priorities[j]) < 0) {
                    // SWAP for priority
                    Priority tempPriority = priorities[i];
                    priorities[i] = priorities[j];
                    priorities[j] = tempPriority;

                    int tempID = ids[i];
                    ids[i] = ids[j];
                    ids[j] = tempID;
                }
            }
        }

        return ids;
    }
}
