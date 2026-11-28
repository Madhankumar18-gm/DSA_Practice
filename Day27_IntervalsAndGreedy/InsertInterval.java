package Day27_IntervalsAndGreedy;

import java.util.*;

/**
 * LeetCode 57: Insert Interval
 *
 * Complexity:
 * - Append + Sort + Merge: O(N log N) time.
 * - Three-Phase Linear Scan: O(N) time, O(N) output space.
 */
public class InsertInterval {

    public static int[][] insertSortMerge(int[][] intervals, int[] newInterval) {
        List<int[]> all = new ArrayList<>(Arrays.asList(intervals));
        all.add(newInterval);
        all.sort((a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> merged = new ArrayList<>();
        for (int[] iv : all) {
            if (merged.isEmpty() || merged.get(merged.size() - 1)[1] < iv[0]) {
                merged.add(iv.clone());
            } else {
                merged.get(merged.size() - 1)[1] = Math.max(merged.get(merged.size() - 1)[1], iv[1]);
            }
        }
        return merged.toArray(new int[0][]);
    }

    public static int[][] insertLinear(int[][] intervals, int[] newInterval) {
        List<int[]> res = new ArrayList<>();
        int i = 0, n = intervals.length;
        int start = newInterval[0], end = newInterval[1];
        while (i < n && intervals[i][1] < start) {
            res.add(intervals[i++]);
        }
        while (i < n && intervals[i][0] <= end) {
            start = Math.min(start, intervals[i][0]);
            end = Math.max(end, intervals[i][1]);
            i++;
        }
        res.add(new int[]{start, end});
        while (i < n) {
            res.add(intervals[i++]);
        }
        return res.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        int[][] r1 = insertSortMerge(new int[][]{{1, 3}, {6, 9}}, new int[]{2, 5});
        assert r1.length == 2 && r1[0][1] == 5 : "SortMerge failed";
        int[][] r2 = insertLinear(new int[][]{{1,2},{3,5},{6,7},{8,10},{12,16}}, new int[]{4,8});
        assert r2.length == 3 && r2[1][0] == 3 && r2[1][1] == 10 : "Linear multi-merge failed";
        int[][] r3 = insertLinear(new int[][]{}, new int[]{5, 7});
        assert r3.length == 1 && r3[0][0] == 5 : "Empty intervals";

        System.out.println("Execution completed successfully for InsertInterval.");
    }
}
