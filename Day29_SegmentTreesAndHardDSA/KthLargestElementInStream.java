package Day29_SegmentTreesAndHardDSA;

import java.util.*;

/**
 * LeetCode 703: Kth Largest Element in a Stream
 *
 * Complexity:
 * - Min-Heap of Size K: O(N log K) constructor, O(log K) per add(), O(K) space.
 */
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

    public int currentSize() {
        return minHeap.size();
    }

    public static void main(String[] args) {
        KthLargestElementInStream kl = new KthLargestElementInStream(3, new int[]{4, 5, 8, 2});
        assert kl.add(3) == 4 : "Add 3 -> 4";
        assert kl.add(5) == 5 : "Add 5 -> 5";
        assert kl.add(10) == 5 : "Add 10 -> 5";
        assert kl.add(9) == 8 : "Add 9 -> 8";
        assert kl.add(4) == 8 : "Add 4 -> 8";
        assert kl.currentSize() == 3 : "Heap size bounded by K";

        System.out.println("Execution completed successfully for KthLargestElementInStream.");
    }
}
