package Day22_SlidingWindowAndTwoPointers;

/**
 * LeetCode 11: Container With Most Water
 *
 * Complexity:
 * - Brute Force All Pairs: O(N^2) time, O(1) space.
 * - Greedy Two Pointers: O(N) time, O(1) space.
 */
public class ContainerWithMostWater {

    public static int maxAreaNaive(int[] height) {
        if (height == null || height.length < 2) return 0;
        int max = 0;
        for (int i = 0; i < height.length; i++) {
            for (int j = i + 1; j < height.length; j++) {
                max = Math.max(max, (j - i) * Math.min(height[i], height[j]));
            }
        }
        return max;
    }

    public static int maxAreaOptimal(int[] height) {
        if (height == null || height.length < 2) return 0;
        int left = 0, right = height.length - 1, max = 0;
        while (left < right) {
            int w = right - left;
            int h = Math.min(height[left], height[right]);
            max = Math.max(max, w * h);
            if (height[left] < height[right]) left++;
            else right--;
        }
        return max;
    }

    public static void main(String[] args) {
        int[] h1 = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        assert maxAreaNaive(h1) == 49 : "Naive failed";
        assert maxAreaOptimal(h1) == 49 : "Optimal failed";
        assert maxAreaOptimal(new int[]{1, 1}) == 1 : "Two lines";
        assert maxAreaOptimal(new int[]{5}) == 0 : "Single line";
        assert maxAreaOptimal(null) == 0 : "Null array";

        System.out.println("Execution completed successfully for ContainerWithMostWater.");
    }
}
