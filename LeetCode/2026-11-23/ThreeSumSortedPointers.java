package Day22_SlidingWindowAndTwoPointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * LeetCode 15: 3Sum
 *
 * Complexity:
 * - Brute Force HashSet: O(N^3) time.
 * - Sort + Converging Two Pointers: O(N^2) time, O(log N) sorting space.
 */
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

    public static List<List<Integer>> threeSumOptimal(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        if (nums == null || nums.length < 3) return res;
        int[] arr = nums.clone();
        Arrays.sort(arr);
        for (int i = 0; i < arr.length - 2; i++) {
            if (arr[i] > 0) break;
            if (i > 0 && arr[i] == arr[i - 1]) continue;
            int left = i + 1, right = arr.length - 1;
            while (left < right) {
                int sum = arr[i] + arr[left] + arr[right];
                if (sum == 0) {
                    res.add(Arrays.asList(arr[i], arr[left], arr[right]));
                    while (left < right && arr[left] == arr[left + 1]) left++;
                    while (left < right && arr[right] == arr[right - 1]) right--;
                    left++;
                    right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int[] a1 = {-1, 0, 1, 2, -1, -4};
        assert threeSumNaive(a1).size() == 2 : "Naive size 2";
        List<List<Integer>> opt = threeSumOptimal(a1);
        assert opt.size() == 2 : "Optimal size 2";
        assert threeSumOptimal(new int[]{0, 0, 0}).size() == 1 : "All zeros";
        assert threeSumOptimal(new int[]{0, 1, 1}).isEmpty() : "No zero triplets";
        assert threeSumOptimal(null).isEmpty() : "Null input";

        System.out.println("Execution completed successfully for ThreeSumSortedPointers.");
    }
}
