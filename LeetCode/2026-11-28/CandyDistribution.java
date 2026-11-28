package Day27_IntervalsAndGreedy;

import java.util.Arrays;

/**
 * LeetCode 135: Candy
 *
 * Complexity:
 * - Two-Pass Left & Right Array Greedy: O(N) time, O(N) space.
 * - One-Pass Up/Down/Peak Slope Counting: O(N) time, O(1) space.
 */
public class CandyDistribution {

    public static int candyTwoPass(int[] ratings) {
        if (ratings == null || ratings.length == 0) return 0;
        int n = ratings.length;
        int[] candies = new int[n];
        Arrays.fill(candies, 1);
        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) candies[i] = candies[i - 1] + 1;
        }
        int total = candies[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) {
                candies[i] = Math.max(candies[i], candies[i + 1] + 1);
            }
            total += candies[i];
        }
        return total;
    }

    public static int candyOnePass(int[] ratings) {
        if (ratings == null || ratings.length == 0) return 0;
        int total = 1, up = 0, down = 0, peak = 0;
        for (int i = 1; i < ratings.length; i++) {
            if (ratings[i] > ratings[i - 1]) {
                up++;
                peak = up;
                down = 0;
                total += 1 + up;
            } else if (ratings[i] == ratings[i - 1]) {
                up = down = peak = 0;
                total += 1;
            } else {
                up = 0;
                down++;
                total += 1 + down + (peak >= down ? -1 : 0);
            }
        }
        return total;
    }

    public static void main(String[] args) {
        assert candyTwoPass(new int[]{1, 0, 2}) == 5 : "TwoPass [1,0,2] failed";
        assert candyOnePass(new int[]{1, 0, 2}) == 5 : "OnePass [1,0,2] failed";
        assert candyOnePass(new int[]{1, 2, 2}) == 4 : "OnePass [1,2,2] failed";
        assert candyOnePass(new int[]{1, 3, 2, 2, 1}) == 7 : "Plateau valley failed";
        assert candyOnePass(new int[]{5}) == 1 : "Single child";

        System.out.println("Execution completed successfully for CandyDistribution.");
    }
}
