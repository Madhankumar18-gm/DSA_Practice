package Day23_TopologicalSortAndDAG;

import java.util.*;

/**
 * LeetCode 444: Sequence Reconstruction
 *
 * Complexity:
 * - Adjacency Pair Verification: O(N + total seq elements) time.
 * - Kahn's BFS Unique Queue Size == 1 Check: O(V + E) time, O(V + E) space.
 */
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

    public static boolean sequenceReconstructionKahn(int[] nums, List<List<Integer>> sequences) {
        if (nums == null || sequences == null) return false;
        int n = nums.length;
        List<Set<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) adj.add(new HashSet<>());
        int[] indegree = new int[n + 1];
        for (List<Integer> seq : sequences) {
            for (int i = 0; i < seq.size() - 1; i++) {
                int u = seq.get(i), v = seq.get(i + 1);
                if (u < 1 || u > n || v < 1 || v > n) return false;
                if (adj.get(u).add(v)) indegree[v]++;
            }
        }
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 1; i <= n; i++) {
            if (indegree[i] == 0) q.offer(i);
        }
        int idx = 0;
        while (!q.isEmpty()) {
            if (q.size() > 1) return false;
            int u = q.poll();
            if (idx >= n || nums[idx++] != u) return false;
            for (int v : adj.get(u)) {
                if (--indegree[v] == 0) q.offer(v);
            }
        }
        return idx == n;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        List<List<Integer>> s1 = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(1, 3));
        assert !sequenceReconstructionPairs(nums, s1) : "Ambiguous sequence should be false";
        List<List<Integer>> s2 = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(1, 3), Arrays.asList(2, 3));
        assert sequenceReconstructionKahn(nums, s2) : "Unique sequence failed";
        assert sequenceReconstructionKahn(new int[]{1}, Collections.singletonList(Collections.singletonList(1))) : "Single element";
        assert !sequenceReconstructionKahn(null, s2) : "Null input";

        System.out.println("Execution completed successfully for SequenceReconstruction.");
    }
}
