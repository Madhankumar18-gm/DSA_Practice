package Day28_DPOnStringsAndTrees;

public class DecodeWaysDP {

    public static int numDecodingsMemo(String s) {
        if (s == null || s.isEmpty()) return 0;
        Integer[] memo = new Integer[s.length()];
        return decode(0, s, memo);
    }

    private static int decode(int i, String s, Integer[] memo) {
        if (i == s.length()) return 1;
        if (s.charAt(i) == '0') return 0;
        if (memo[i] != null) return memo[i];
        int ways = decode(i + 1, s, memo);
        if (i + 1 < s.length()) {
            int two = (s.charAt(i) - '0') * 10 + (s.charAt(i + 1) - '0');
            if (two <= 26) ways += decode(i + 2, s, memo);
        }
        return memo[i] = ways;
    }

    public static void main(String[] args) {
        assert numDecodingsMemo("226") == 3 : "Memo 226 failed";
    }
}
