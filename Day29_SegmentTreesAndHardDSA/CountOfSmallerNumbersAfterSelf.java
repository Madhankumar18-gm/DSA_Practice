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
}
