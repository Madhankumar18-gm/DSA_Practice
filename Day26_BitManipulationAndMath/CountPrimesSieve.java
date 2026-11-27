package Day26_BitManipulationAndMath;

import java.util.Arrays;

public class CountPrimesSieve {

    public static int countPrimesTrial(int n) {
        int count = 0;
        for (int i = 2; i < n; i++) {
            if (isPrime(i)) count++;
        }
        return count;
    }

    private static boolean isPrime(int x) {
        if (x < 2) return false;
        for (int d = 2; d * d <= x; d++) {
            if (x % d == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        assert countPrimesTrial(10) == 4 : "Trial 10 failed";
    }
}
