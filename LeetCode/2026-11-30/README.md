# 📅 Daily LeetCode & Data Structures Study Log - November 30, 2026

## 🎯 Day 29 Focus: Segment Trees, Fenwick Trees & Design DSA

Today's practice covers **9 comprehensive Segment Trees, Fenwick Trees & Design DSA problems** in Java, complete with naive/initial implementations, optimal solutions, comprehensive assertion test suites, and asymptotic complexity analysis.

---

## 💡 Topic Overview & Key Mechanics

1. **Fenwick Trees (BIT) & Segment Trees**: Supporting $O(\log N)$ point updates and dynamic range sum/min queries across mutable arrays.
2. **Static $O(1)$ Range Minimum Query (Sparse Table)**: Precomputing power-of-two interval minimums in $O(N \log N)$ for constant-time idempotent queries.
3. **Real-Time Design & Streaming Systems**: Combining HashMaps, balanced TreeMaps, Binary Search, and $K$-way Min-Heaps for Twitter feeds, Versioned KV stores, and Live Stock Trackers.

---

## 📝 Problem Summary Table (Day 29 - 9 Problems)

| # | Problem Name | Difficulty | Key Concepts / Pattern | File Link |
|---|---|---|---|---|
| 1 (P247) | **[LeetCode 307] Range Sum Query - Mutable (Fenwick Tree / BIT)** | Medium | Binary Indexed Tree (Fenwick Tree) | [RangeSumQueryFenwickTree.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-30/RangeSumQueryFenwickTree.java) |
| 2 (P248) | **Segment Tree Range Sum & Update** | Medium | Recursive & Iterative Segment Tree | [RangeSumQuerySegmentTree.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-30/RangeSumQuerySegmentTree.java) |
| 3 (P249) | **[LeetCode 315] Count of Smaller Numbers After Self** | Hard | Merge Sort Index Inversion Tracking | [CountOfSmallerNumbersAfterSelf.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-30/CountOfSmallerNumbersAfterSelf.java) |
| 4 (P250) | **[LeetCode 732] My Calendar III** | Hard | TreeMap Boundary Sweep-Line | [MyCalendarIII.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-30/MyCalendarIII.java) |
| 5 (P251) | **[LeetCode 981] Time Based Key-Value Store** | Medium | HashMap + Binary Search Timestamp | [TimeBasedKeyValueStore.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-30/TimeBasedKeyValueStore.java) |
| 6 (P252) | **[LeetCode 355] Design Twitter** | Medium | Follow Graph + K-Way Max-Heap Merge | [DesignTwitter.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-30/DesignTwitter.java) |
| 7 (P253) | **[LeetCode 703] Kth Largest Element in a Stream** | Easy | Fixed-Size K Min-Heap Stream | [KthLargestElementInStream.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-30/KthLargestElementInStream.java) |
| 8 (P254) | **[LeetCode 2034] Stock Price Fluctuation** | Medium | HashMap + TreeMap Frequency Multiset | [StockPriceFluctuation.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-30/StockPriceFluctuation.java) |
| 9 (P255) | **Range Minimum Query (Sparse Table RMQ)** | Medium | Sparse Table O(1) Idempotent RMQ | [RangeMinimumQuerySparseTable.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-30/RangeMinimumQuerySparseTable.java) |

---

## 🛠️ Verification & Test Suite

All solutions have been verified using inline test harnesses and Java assertions (`java -ea`):
```bash
javac Day29_SegmentTreesAndHardDSA/*.java
java -ea -cp . Day29_SegmentTreesAndHardDSA.RangeSumQueryFenwickTree
java -ea -cp . Day29_SegmentTreesAndHardDSA.RangeSumQuerySegmentTree
java -ea -cp . Day29_SegmentTreesAndHardDSA.CountOfSmallerNumbersAfterSelf
java -ea -cp . Day29_SegmentTreesAndHardDSA.MyCalendarIII
java -ea -cp . Day29_SegmentTreesAndHardDSA.TimeBasedKeyValueStore
java -ea -cp . Day29_SegmentTreesAndHardDSA.DesignTwitter
java -ea -cp . Day29_SegmentTreesAndHardDSA.KthLargestElementInStream
java -ea -cp . Day29_SegmentTreesAndHardDSA.StockPriceFluctuation
java -ea -cp . Day29_SegmentTreesAndHardDSA.RangeMinimumQuerySparseTable
```

All 9 files passed all assertion checks cleanly!
