package Day21_BinarySearchAndSorting;

/**
 * LeetCode 875: Koko Eating Bananas
 *
 * Complexity:
 * - Linear Search on Speed: O(N * max(piles)) time, O(1) space.
 * - Binary Search on Answer: O(N log(max(piles))) time, O(1) space.
 */
public class KokoEatingBananas {

    public static int minEatingSpeedNaive(int[] piles, int h) {
        if (piles == null || piles.length == 0) return 0;
        int max = 1;
        for (int p : piles) max = Math.max(max, p);
        for (int speed = 1; speed <= max; speed++) {
            if (canFinish(piles, speed, h)) return speed;
        }
        return max;
    }

    private static boolean canFinish(int[] piles, int speed, int h) {
        long hours = 0;
        for (int p : piles) {
            hours += (p + speed - 1L) / speed;
        }
        return hours <= h;
    }

    public static int minEatingSpeedOptimal(int[] piles, int h) {
        if (piles == null || piles.length == 0) return 0;
        int left = 1, right = 1;
        for (int p : piles) right = Math.max(right, p);
        int ans = right;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (canFinish(piles, mid, h)) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] p1 = {3, 6, 7, 11};
        assert minEatingSpeedNaive(p1, 8) == 4 : "Naive failed";
        assert minEatingSpeedOptimal(p1, 8) == 4 : "Optimal failed";
        assert minEatingSpeedOptimal(new int[]{30, 11, 23, 4, 20}, 5) == 30 : "Exact pile count hours";
        assert minEatingSpeedOptimal(new int[]{30, 11, 23, 4, 20}, 6) == 23 : "One spare hour";
        assert minEatingSpeedOptimal(new int[]{805306368, 805306368, 805306368}, 1000000000) == 3 : "Overflow prevention";
        assert minEatingSpeedOptimal(null, 5) == 0 : "Null input";

        System.out.println("Execution completed successfully for KokoEatingBananas.");
    }
}
