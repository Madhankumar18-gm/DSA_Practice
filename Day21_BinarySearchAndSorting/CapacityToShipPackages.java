package Day21_BinarySearchAndSorting;

public class CapacityToShipPackages {

    public static int shipWithinDaysLinear(int[] weights, int days) {
        if (weights == null || weights.length == 0) return 0;
        int low = 0, high = 0;
        for (int w : weights) {
            low = Math.max(low, w);
            high += w;
        }
        for (int cap = low; cap <= high; cap++) {
            if (canShip(weights, days, cap)) return cap;
        }
        return high;
    }

    private static boolean canShip(int[] weights, int days, int cap) {
        int usedDays = 1, curLoad = 0;
        for (int w : weights) {
            if (curLoad + w > cap) {
                usedDays++;
                curLoad = 0;
            }
            curLoad += w;
        }
        return usedDays <= days;
    }

    public static void main(String[] args) {
        int[] w1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        assert shipWithinDaysLinear(w1, 5) == 15 : "Linear failed";
    }
}
