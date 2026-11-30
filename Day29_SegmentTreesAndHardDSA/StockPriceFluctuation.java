package Day29_SegmentTreesAndHardDSA;

import java.util.*;

/**
 * LeetCode 2034: Stock Price Fluctuation
 *
 * Complexity:
 * - update(): O(log N) via HashMap + TreeMap price frequency table.
 * - current(), maximum(), minimum(): O(1) time.
 */
public class StockPriceFluctuation {

    private int latestTimestamp = 0;
    private final Map<Integer, Integer> tsToPrice = new HashMap<>();
    private final TreeMap<Integer, Integer> priceFreq = new TreeMap<>();

    public void update(int timestamp, int price) {
        latestTimestamp = Math.max(latestTimestamp, timestamp);
        if (tsToPrice.containsKey(timestamp)) {
            int oldPrice = tsToPrice.get(timestamp);
            int cnt = priceFreq.get(oldPrice) - 1;
            if (cnt == 0) priceFreq.remove(oldPrice);
            else priceFreq.put(oldPrice, cnt);
        }
        tsToPrice.put(timestamp, price);
        priceFreq.put(price, priceFreq.getOrDefault(price, 0) + 1);
    }

    public int current() {
        return tsToPrice.get(latestTimestamp);
    }

    public int maximum() {
        return priceFreq.lastKey();
    }

    public int minimum() {
        return priceFreq.firstKey();
    }

    public static void main(String[] args) {
        StockPriceFluctuation sp = new StockPriceFluctuation();
        sp.update(1, 10);
        sp.update(2, 5);
        assert sp.current() == 5 && sp.maximum() == 10 && sp.minimum() == 5 : "Basic checks";
        sp.update(1, 3);
        assert sp.maximum() == 5 && sp.minimum() == 3 : "Correction overwrite failed";
        sp.update(4, 2);
        assert sp.current() == 2 && sp.minimum() == 2 : "Latest and min update";

        System.out.println("Execution completed successfully for StockPriceFluctuation.");
    }
}
