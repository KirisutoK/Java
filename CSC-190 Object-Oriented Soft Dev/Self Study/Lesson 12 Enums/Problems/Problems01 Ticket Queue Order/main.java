// Creation Date: December 18, 2026. at 9:45 AM
// Last Modified: December 20, 2026. at 12:54 AM

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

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
        // BUCKET SORT
        // CREATE BUCKETS
        List<List<Integer>> Buckets = new ArrayList<>(); //USE LIST BECAUSE OF INDEX REASON
        for (Priority p : Priority.values()) {
            Buckets.add(new ArrayList<>());
        }

        // DISTRIBUTE
        // NOTE: 0 = LOW, 1 = MEDIUM, 2 = HIGH, 3 = URGENT
        for (int i = 0; i < priorities.length; i++) {
            if (priorities[i].compareTo(Priority.LOW)==0) {
                Buckets.get(0).add(ids[i]);
            } else if (priorities[i].compareTo(Priority.MEDIUM)==0) {
                Buckets.get(1).add(ids[i]);
            } else if (priorities[i].compareTo(Priority.HIGH)==0) {
                Buckets.get(2).add(ids[i]);
            } else if (priorities[i].compareTo(Priority.URGENT)==0) {
                Buckets.get(3).add(ids[i]);
            }

            // OR CAN JUST DO: Buckets.get(priorities[i].ordinal()).add(ids[i]);
        }

        // ADD THEM ALL UP
        int pos = 0;
        int[] queueOrder = new int[ids.length];
        for (int b = Buckets.size()-1; b >= 0; b--) {
            for (Integer i:Buckets.get(b)) {
                queueOrder[pos] = i;
                pos++;
            }
        }

        return queueOrder;
    }
}
