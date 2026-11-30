package Day29_SegmentTreesAndHardDSA;

import java.util.*;

public class CountOfSmallerNumbersAfterSelf {

    public static List<Integer> countSmallerNaive(int[] nums) {
        List<Integer> res = new ArrayList<>();
        if (nums == null) return res;
        for (int i = 0; i < nums.length; i++) {
            int cnt = 0;
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[j] < nums[i]) cnt++;
            }
            res.add(cnt);
        }
        return res;
    }

    public static void main(String[] args) {
        assert Arrays.asList(2, 1, 1, 0).equals(countSmallerNaive(new int[]{5, 2, 6, 1})) : "Naive failed";
    }
}
