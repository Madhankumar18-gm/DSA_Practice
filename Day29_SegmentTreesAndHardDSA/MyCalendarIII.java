package Day29_SegmentTreesAndHardDSA;

import java.util.*;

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
}
