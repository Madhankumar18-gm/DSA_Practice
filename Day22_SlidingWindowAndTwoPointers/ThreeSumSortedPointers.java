package Day22_SlidingWindowAndTwoPointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ThreeSumSortedPointers {

    public static List<List<Integer>> threeSumNaive(int[] nums) {
        Set<List<Integer>> res = new HashSet<>();
        if (nums == null || nums.length < 3) return new ArrayList<>();
        int[] copy = nums.clone();
        Arrays.sort(copy);
        for (int i = 0; i < copy.length; i++) {
            for (int j = i + 1; j < copy.length; j++) {
                for (int k = j + 1; k < copy.length; k++) {
                    if (copy[i] + copy[j] + copy[k] == 0) {
                        res.add(Arrays.asList(copy[i], copy[j], copy[k]));
                    }
                }
            }
        }
        return new ArrayList<>(res);
    }

    public static void main(String[] args) {
        int[] a1 = {-1, 0, 1, 2, -1, -4};
        assert threeSumNaive(a1).size() == 2 : "Naive size 2";
    }
}
