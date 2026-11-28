package Day27_IntervalsAndGreedy;

import java.util.*;

/**
 * LeetCode 763: Partition Labels
 *
 * Complexity:
 * - Merge Intervals of Character Spans: O(N) time, O(26) space.
 * - Greedy Last-Index Window Expansion: O(N) time, O(1) space.
 */
public class PartitionLabels {

    public static List<Integer> partitionLabelsSetCheck(String s) {
        List<Integer> res = new ArrayList<>();
        if (s == null || s.isEmpty()) return res;
        int[] total = new int[26];
        for (char c : s.toCharArray()) total[c - 'a']++;
        Set<Character> active = new HashSet<>();
        int start = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            active.add(c);
            if (--total[c - 'a'] == 0) active.remove(c);
            if (active.isEmpty()) {
                res.add(i - start + 1);
                start = i + 1;
            }
        }
        return res;
    }

    public static List<Integer> partitionLabelsGreedy(String s) {
        List<Integer> res = new ArrayList<>();
        if (s == null || s.isEmpty()) return res;
        int[] last = new int[26];
        for (int i = 0; i < s.length(); i++) last[s.charAt(i) - 'a'] = i;
        int start = 0, end = 0;
        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, last[s.charAt(i) - 'a']);
            if (i == end) {
                res.add(end - start + 1);
                start = i + 1;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        assert Arrays.asList(9, 7, 8).equals(partitionLabelsSetCheck("ababcbacadefegdehijhklij")) : "SetCheck failed";
        assert Arrays.asList(9, 7, 8).equals(partitionLabelsGreedy("ababcbacadefegdehijhklij")) : "Greedy failed";
        assert Collections.singletonList(10).equals(partitionLabelsGreedy("eccbbbbdec")) : "Single partition";

        System.out.println("Execution completed successfully for PartitionLabels.");
    }
}
