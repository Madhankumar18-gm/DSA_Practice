package Day22_SlidingWindowAndTwoPointers;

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

    public static void main(String[] args) {
        int[] h1 = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        assert maxAreaNaive(h1) == 49 : "Naive failed";
    }
}
