package Day29_SegmentTreesAndHardDSA;

import java.util.*;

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

    public static void main(String[] args) {
        TimeBasedKeyValueStore tm = new TimeBasedKeyValueStore();
        tm.setTreeMap("foo", "bar", 1);
        assert "bar".equals(tm.getTreeMap("foo", 1)) : "TreeMap t=1";
        assert "bar".equals(tm.getTreeMap("foo", 3)) : "TreeMap t=3 floor";
    }
}
