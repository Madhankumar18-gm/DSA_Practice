package Day26_BitManipulationAndMath;

import java.util.Arrays;

/**
 * LeetCode 204: Count Primes
 *
 * Complexity:
 * - Trial Division: O(N sqrt(N)) time, O(1) space.
 * - Sieve of Eratosthenes: O(N log log N) time, O(N) space.
 */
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

    public static int countPrimesSieve(int n) {
        if (n <= 2) return 0;
        boolean[] isPrime = new boolean[n];
        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;
        for (int p = 2; (long) p * p < n; p++) {
            if (isPrime[p]) {
                for (int mult = p * p; mult < n; mult += p) {
                    isPrime[mult] = false;
                }
            }
        }
        int count = 0;
        for (boolean b : isPrime) {
            if (b) count++;
        }
        return count;
    }

    public static void main(String[] args) {
        assert countPrimesTrial(10) == 4 : "Trial 10 failed";
        assert countPrimesSieve(10) == 4 : "Sieve 10 failed";
        assert countPrimesSieve(100) == 25 : "Sieve 100 failed";
        assert countPrimesSieve(0) == 0 : "n=0";
        assert countPrimesSieve(2) == 0 : "Strictly less than 2";

        System.out.println("Execution completed successfully for CountPrimesSieve.");
    }
}
