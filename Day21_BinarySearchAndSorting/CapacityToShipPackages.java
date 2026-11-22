package Day21_BinarySearchAndSorting;

/**
 * LeetCode 1011: Capacity To Ship Packages Within D Days
 *
 * Complexity:
 * - Greedy Feasibility Check: O(N) per candidate capacity.
 * - Binary Search Range [max(W), sum(W)]: O(N log(sum(W))) time, O(1) space.
 */
public class CapacityToShipPackages {

    public static int shipWithinDaysLinear(int[] weights, int days) {
        if (weights == null || weights.length == 0) return 0;
        int low = 0, high = 0;
        for (int w : weights) {
            low = Math.max(low, w);
            high += w;
        }
        for (int cap = low; cap <= high; cap++) {
            if (canShip(weights, days, cap)) return cap;
        }
        return high;
    }

    private static boolean canShip(int[] weights, int days, int cap) {
        int usedDays = 1, curLoad = 0;
        for (int w : weights) {
            if (curLoad + w > cap) {
                usedDays++;
                curLoad = 0;
            }
            curLoad += w;
        }
        return usedDays <= days;
    }

    public static int shipWithinDaysBinary(int[] weights, int days) {
        if (weights == null || weights.length == 0) return 0;
        int left = 0, right = 0;
        for (int w : weights) {
            left = Math.max(left, w);
            right += w;
        }
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (canShip(weights, days, mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    public static void main(String[] args) {
        int[] w1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        assert shipWithinDaysLinear(w1, 5) == 15 : "Linear failed";
        assert shipWithinDaysBinary(w1, 5) == 15 : "Binary failed";
        assert shipWithinDaysBinary(new int[]{3, 2, 2, 4, 1, 4}, 3) == 6 : "Test 2 failed";
        assert shipWithinDaysBinary(new int[]{1, 2, 3, 1, 1}, 4) == 3 : "Test 3 failed";
        assert shipWithinDaysBinary(null, 3) == 0 : "Null input";

        System.out.println("Execution completed successfully for CapacityToShipPackages.");
    }
}
