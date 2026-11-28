package Day27_IntervalsAndGreedy;

import java.util.Arrays;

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

    public static void main(String[] args) {
        int[] a1 = {900, 940, 950, 1100, 1500, 1800};
        int[] d1 = {910, 1200, 1120, 1130, 1900, 2000};
        assert minPlatformsNaive(a1, d1) == 3 : "Naive failed";
    }
}
