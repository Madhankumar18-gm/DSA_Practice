package Day27_IntervalsAndGreedy;

import java.util.Arrays;

/**
 * LeetCode 435: Non-overlapping Intervals
 *
 * Complexity:
 * - Sort by Start + Greedy End Minimization: O(N log N) time.
 * - Classic Interval Scheduling (Sort by End): O(N log N) time, O(1) extra space.
 */
public class NonOverlappingIntervals {

    public static int eraseOverlapSortByStart(int[][] intervals) {
        if (intervals == null || intervals.length == 0) return 0;
        int[][] arr = intervals.clone();
        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));
        int removals = 0, prevEnd = arr[0][1];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i][0] < prevEnd) {
                removals++;
                prevEnd = Math.min(prevEnd, arr[i][1]);
            } else {
                prevEnd = arr[i][1];
            }
        }
        return removals;
    }

    public static int eraseOverlapSortByEnd(int[][] intervals) {
        if (intervals == null || intervals.length == 0) return 0;
        int[][] arr = intervals.clone();
        Arrays.sort(arr, (a, b) -> Integer.compare(a[1], b[1]));
        int keep = 1, lastEnd = arr[0][1];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i][0] >= lastEnd) {
                keep++;
                lastEnd = arr[i][1];
            }
        }
        return arr.length - keep;
    }

    public static void main(String[] args) {
        assert eraseOverlapSortByStart(new int[][]{{1,2},{2,3},{3,4},{1,3}}) == 1 : "Start sort failed";
        assert eraseOverlapSortByEnd(new int[][]{{1,2},{1,2},{1,2}}) == 2 : "Duplicate intervals failed";
        assert eraseOverlapSortByEnd(new int[][]{{1,2},{2,3}}) == 0 : "Touching endpoints do not overlap";
        assert eraseOverlapSortByEnd(null) == 0 : "Null input";

        System.out.println("Execution completed successfully for NonOverlappingIntervals.");
    }
}
