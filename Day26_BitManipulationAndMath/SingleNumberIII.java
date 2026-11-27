package Day26_BitManipulationAndMath;

import java.util.*;

public class SingleNumberIII {

    public static int[] singleNumberHashSet(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int x : nums) {
            if (!set.add(x)) set.remove(x);
        }
        int[] res = new int[2];
        int idx = 0;
        for (int x : set) res[idx++] = x;
        return res;
    }
}
