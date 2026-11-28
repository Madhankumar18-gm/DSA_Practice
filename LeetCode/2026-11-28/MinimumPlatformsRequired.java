package Day27_IntervalsAndGreedy;

import java.util.Arrays;

/**
 * Minimum Platforms Required at a Railway Station
 *
 * Complexity:
 * - Naive Overlap Check: O(N^2) time, O(1) space.
 * - Sorted Arrival/Departure Two-Pointer Sweep: O(N log N) time, O(1) space.
 */
public class MinimumPlatformsRequired {

    public static int minPlatformsNaive(int[] arr, int[] dep) {
        if (arr == null || arr.length == 0) return 0;
        int n = arr.length, maxPlat = 1;
        for (int i = 0; i < n; i++) {
            int cur = 1;
            for (int j = 0; j < n; j++) {
                if (i != j && arr[i] >= arr[j] && arr[i] <= dep[j]) cur++;
            }
            maxPlat = Math.max(maxPlat, cur);
        }
        return maxPlat;
    }

    public static int minPlatformsSweep(int[] arr, int[] dep) {
        if (arr == null || arr.length == 0) return 0;
        int[] a = arr.clone(), d = dep.clone();
        Arrays.sort(a);
        Arrays.sort(d);
        int i = 0, j = 0, cur = 0, maxPlat = 0;
        while (i < a.length && j < d.length) {
            if (a[i] <= d[j]) {
                cur++;
                maxPlat = Math.max(maxPlat, cur);
                i++;
            } else {
                cur--;
                j++;
            }
        }
        return maxPlat;
    }

    public static void main(String[] args) {
        int[] a1 = {900, 940, 950, 1100, 1500, 1800};
        int[] d1 = {910, 1200, 1120, 1130, 1900, 2000};
        assert minPlatformsNaive(a1, d1) == 3 : "Naive failed";
        assert minPlatformsSweep(a1, d1) == 3 : "Sweep failed";
        assert minPlatformsSweep(new int[]{900, 1100}, new int[]{1000, 1200}) == 1 : "Disjoint trains = 1";
        assert minPlatformsSweep(null, null) == 0 : "Null arrays";

        System.out.println("Execution completed successfully for MinimumPlatformsRequired.");
    }
}
