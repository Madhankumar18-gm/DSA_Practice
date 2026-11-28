package Day27_IntervalsAndGreedy;

import java.util.*;

/**
 * LeetCode 1094: Car Pooling
 *
 * Complexity:
 * - TreeMap Event Sweep: O(N log N) time, O(N) space.
 * - Difference Bucket Array: O(N + maxStop) time, O(maxStop) space.
 */
public class CarPooling {

    public static boolean carPoolingTreeMap(int[][] trips, int capacity) {
        TreeMap<Integer, Integer> events = new TreeMap<>();
        for (int[] t : trips) {
            events.put(t[1], events.getOrDefault(t[1], 0) + t[0]);
            events.put(t[2], events.getOrDefault(t[2], 0) - t[0]);
        }
        int load = 0;
        for (int delta : events.values()) {
            load += delta;
            if (load > capacity) return false;
        }
        return true;
    }

    public static boolean carPoolingBucket(int[][] trips, int capacity) {
        int[] stops = new int[1001];
        for (int[] t : trips) {
            stops[t[1]] += t[0];
            stops[t[2]] -= t[0];
        }
        int load = 0;
        for (int delta : stops) {
            load += delta;
            if (load > capacity) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        assert !carPoolingTreeMap(new int[][]{{2, 1, 5}, {3, 3, 7}}, 4) : "TreeMap cap 4 false";
        assert carPoolingBucket(new int[][]{{2, 1, 5}, {3, 3, 7}}, 5) : "Bucket cap 5 true";
        assert carPoolingBucket(new int[][]{{2, 1, 5}, {3, 5, 7}}, 3) : "Drop-off before pickup";

        System.out.println("Execution completed successfully for CarPooling.");
    }
}
