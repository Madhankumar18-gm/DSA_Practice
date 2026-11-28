package Day27_IntervalsAndGreedy;

import java.util.*;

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

    public static void main(String[] args) {
        int[][] r1 = insertSortMerge(new int[][]{{1, 3}, {6, 9}}, new int[]{2, 5});
        assert r1.length == 2 && r1[0][1] == 5 : "SortMerge failed";
    }
}
