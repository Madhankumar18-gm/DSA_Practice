package Day27_IntervalsAndGreedy;

import java.util.Arrays;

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

    public static void main(String[] args) {
        assert candyTwoPass(new int[]{1, 0, 2}) == 5 : "TwoPass [1,0,2] failed";
    }
}
