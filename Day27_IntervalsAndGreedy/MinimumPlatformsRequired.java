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
}
