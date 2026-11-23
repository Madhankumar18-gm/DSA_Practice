package Day22_SlidingWindowAndTwoPointers;

import java.util.HashMap;
import java.util.Map;

public class FruitIntoBaskets {

    public static int totalFruitNaive(int[] fruits) {
        if (fruits == null || fruits.length == 0) return 0;
        int max = 0;
        for (int i = 0; i < fruits.length; i++) {
            Map<Integer, Integer> seen = new HashMap<>();
            for (int j = i; j < fruits.length; j++) {
                seen.put(fruits[j], 1);
                if (seen.size() > 2) break;
                max = Math.max(max, j - i + 1);
            }
        }
        return max;
    }

    public static void main(String[] args) {
        assert totalFruitNaive(new int[]{1, 2, 1}) == 3 : "Naive failed";
    }
}
