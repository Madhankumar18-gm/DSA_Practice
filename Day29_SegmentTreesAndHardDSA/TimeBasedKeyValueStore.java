package Day29_SegmentTreesAndHardDSA;

import java.util.*;

/**
 * LeetCode 981: Time Based Key-Value Store
 *
 * Complexity:
 * - set(): O(1) amortized time.
 * - get() via Binary Search: O(log N) time, TreeMap floorEntry: O(log N) time.
 */
public class TimeBasedKeyValueStore {

    private final Map<String, TreeMap<Integer, String>> treeStore = new HashMap<>();

    public void setTreeMap(String key, String value, int timestamp) {
        treeStore.computeIfAbsent(key, k -> new TreeMap<>()).put(timestamp, value);
    }

    public String getTreeMap(String key, int timestamp) {
        TreeMap<Integer, String> map = treeStore.get(key);
        if (map == null) return "";
        Map.Entry<Integer, String> entry = map.floorEntry(timestamp);
        return entry == null ? "" : entry.getValue();
    }

    private static class TimeVal {
        final int ts;
        final String val;
        TimeVal(int ts, String val) { this.ts = ts; this.val = val; }
    }

    private final Map<String, List<TimeVal>> listStore = new HashMap<>();

    public void set(String key, String value, int timestamp) {
        listStore.computeIfAbsent(key, k -> new ArrayList<>()).add(new TimeVal(timestamp, value));
    }

    public String get(String key, int timestamp) {
        List<TimeVal> list = listStore.get(key);
        if (list == null || list.isEmpty()) return "";
        int left = 0, right = list.size() - 1;
        String ans = "";
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (list.get(mid).ts <= timestamp) {
                ans = list.get(mid).val;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        TimeBasedKeyValueStore tm = new TimeBasedKeyValueStore();
        tm.setTreeMap("foo", "bar", 1);
        assert "bar".equals(tm.getTreeMap("foo", 1)) : "TreeMap t=1";
        assert "bar".equals(tm.getTreeMap("foo", 3)) : "TreeMap t=3 floor";
        tm.set("foo", "bar", 1);
        assert "bar".equals(tm.get("foo", 3)) : "BinarySearch t=3";
        tm.set("foo", "bar2", 4);
        assert "bar2".equals(tm.get("foo", 4)) : "BinarySearch t=4";
        assert "bar2".equals(tm.get("foo", 5)) : "BinarySearch t=5";
        assert "".equals(tm.get("foo", 0)) : "Before first timestamp";
        assert "".equals(tm.get("missing", 10)) : "Missing key";

        System.out.println("Execution completed successfully for TimeBasedKeyValueStore.");
    }
}
