package Day29_SegmentTreesAndHardDSA;

import java.util.*;

/**
 * LeetCode 732: My Calendar III
 *
 * Complexity:
 * - TreeMap Sweep-Line Delta Booking: O(N) per book() call, O(N^2) overall across N bookings.
 */
public class MyCalendarIII {

    private final TreeMap<Integer, Integer> timeline = new TreeMap<>();

    public int book(int startTime, int endTime) {
        timeline.put(startTime, timeline.getOrDefault(startTime, 0) + 1);
        timeline.put(endTime, timeline.getOrDefault(endTime, 0) - 1);
        int active = 0, maxK = 0;
        for (int delta : timeline.values()) {
            active += delta;
            maxK = Math.max(maxK, active);
        }
        return maxK;
    }

    public int getCurrentActiveEventsCount(int point) {
        int active = 0;
        for (Map.Entry<Integer, Integer> entry : timeline.headMap(point, true).entrySet()) {
            active += entry.getValue();
        }
        return active;
    }

    public static void main(String[] args) {
        MyCalendarIII cal = new MyCalendarIII();
        assert cal.book(10, 20) == 1 : "Booking 1";
        assert cal.book(50, 60) == 1 : "Booking 2";
        assert cal.book(10, 40) == 2 : "Booking 3";
        assert cal.book(5, 15) == 3 : "Triple overlap";
        assert cal.book(5, 10) == 3 : "Half-open touch";
        assert cal.book(25, 55) == 3 : "Wide overlap";
        assert cal.getCurrentActiveEventsCount(12) == 3 : "Point query active events";

        System.out.println("Execution completed successfully for MyCalendarIII.");
    }
}
