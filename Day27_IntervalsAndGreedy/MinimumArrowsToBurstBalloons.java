package Day27_IntervalsAndGreedy;

import java.util.Arrays;

/**
 * LeetCode 452: Minimum Number of Arrows to Burst Balloons
 *
 * Complexity:
 * - Greedy Intersection by End Time: O(N log N) time, O(1) space.
 */
public class MinimumArrowsToBurstBalloons {

    public static int findMinArrowShotsByStart(int[][] points) {
        if (points == null || points.length == 0) return 0;
        int[][] arr = points.clone();
        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));
        int arrows = 1, curEnd = arr[0][1];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i][0] > curEnd) {
                arrows++;
                curEnd = arr[i][1];
            } else {
                curEnd = Math.min(curEnd, arr[i][1]);
            }
        }
        return arrows;
    }

    public static int findMinArrowShotsByEnd(int[][] points) {
        if (points == null || points.length == 0) return 0;
        int[][] arr = points.clone();
        Arrays.sort(arr, (a, b) -> Integer.compare(a[1], b[1]));
        int arrows = 1, arrowPos = arr[0][1];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i][0] > arrowPos) {
                arrows++;
                arrowPos = arr[i][1];
            }
        }
        return arrows;
    }

    public static void main(String[] args) {
        assert findMinArrowShotsByStart(new int[][]{{10,16},{2,8},{1,6},{7,12}}) == 2 : "Start failed";
        assert findMinArrowShotsByEnd(new int[][]{{1,2},{3,4},{5,6},{7,8}}) == 4 : "Disjoint failed";
        assert findMinArrowShotsByEnd(new int[][]{{-2147483646,-2147483645},{2147483646,2147483647}}) == 2 : "Integer overflow comparator safe";

        System.out.println("Execution completed successfully for MinimumArrowsToBurstBalloons.");
    }
}
