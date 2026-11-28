package Day27_IntervalsAndGreedy;

import java.util.*;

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

    public static void main(String[] args) {
        assert minMeetingRoomsHeap(new int[][]{{0, 30}, {5, 10}, {15, 20}}) == 2 : "Heap failed";
    }
}
