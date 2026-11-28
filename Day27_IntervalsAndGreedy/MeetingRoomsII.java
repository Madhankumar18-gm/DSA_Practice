package Day27_IntervalsAndGreedy;

import java.util.*;

/**
 * LeetCode 253: Meeting Rooms II
 *
 * Complexity:
 * - Min-Heap End Time Tracking: O(N log N) time, O(N) space.
 * - Chronological Start/End Two-Pointers: O(N log N) time, O(N) space.
 */
public class MeetingRoomsII {

    public static int minMeetingRoomsHeap(int[][] intervals) {
        if (intervals == null || intervals.length == 0) return 0;
        int[][] arr = intervals.clone();
        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int[] iv : arr) {
            if (!minHeap.isEmpty() && minHeap.peek() <= iv[0]) {
                minHeap.poll();
            }
            minHeap.offer(iv[1]);
        }
        return minHeap.size();
    }

    public static int minMeetingRoomsChronological(int[][] intervals) {
        if (intervals == null || intervals.length == 0) return 0;
        int n = intervals.length;
        int[] starts = new int[n], ends = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);
        int rooms = 0, ePtr = 0;
        for (int sPtr = 0; sPtr < n; sPtr++) {
            if (starts[sPtr] < ends[ePtr]) {
                rooms++;
            } else {
                ePtr++;
            }
        }
        return rooms;
    }

    public static void main(String[] args) {
        assert minMeetingRoomsHeap(new int[][]{{0, 30}, {5, 10}, {15, 20}}) == 2 : "Heap failed";
        assert minMeetingRoomsChronological(new int[][]{{0, 30}, {5, 10}, {15, 20}}) == 2 : "Chronological failed";
        assert minMeetingRoomsChronological(new int[][]{{7, 10}, {2, 4}}) == 1 : "Non-overlapping = 1";
        assert minMeetingRoomsChronological(null) == 0 : "Null input";

        System.out.println("Execution completed successfully for MeetingRoomsII.");
    }
}
