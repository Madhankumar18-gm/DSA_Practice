package Day29_SegmentTreesAndHardDSA;

import java.util.*;

public class KthLargestElementInStream {

    private final int k;
    private final PriorityQueue<Integer> minHeap = new PriorityQueue<>();

    public KthLargestElementInStream(int k, int[] nums) {
        this.k = k;
        if (nums != null) {
            for (int x : nums) add(x);
        }
    }

    public int add(int val) {
        minHeap.offer(val);
        if (minHeap.size() > k) minHeap.poll();
        return minHeap.peek();
    }
}
