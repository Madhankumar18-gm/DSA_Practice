package Day27_IntervalsAndGreedy;

import java.util.*;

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

    public static void main(String[] args) {
        assert !carPoolingTreeMap(new int[][]{{2, 1, 5}, {3, 3, 7}}, 4) : "TreeMap cap 4 false";
    }
}
