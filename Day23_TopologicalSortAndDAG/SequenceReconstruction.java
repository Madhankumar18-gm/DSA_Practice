package Day23_TopologicalSortAndDAG;

import java.util.*;

public class SequenceReconstruction {

    public static boolean sequenceReconstructionPairs(int[] nums, List<List<Integer>> sequences) {
        if (nums == null || sequences == null) return false;
        int n = nums.length;
        int[] pos = new int[n + 1];
        for (int i = 0; i < n; i++) pos[nums[i]] = i;
        boolean[] adjFound = new boolean[n];
        for (List<Integer> seq : sequences) {
            for (int i = 0; i < seq.size() - 1; i++) {
                int u = seq.get(i), v = seq.get(i + 1);
                if (u < 1 || u > n || v < 1 || v > n || pos[u] >= pos[v]) return false;
                if (pos[u] + 1 == pos[v]) adjFound[pos[u]] = true;
            }
        }
        for (int i = 0; i < n - 1; i++) {
            if (!adjFound[i]) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        List<List<Integer>> s1 = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(1, 3));
        assert !sequenceReconstructionPairs(nums, s1) : "Ambiguous sequence should be false";
    }
}
