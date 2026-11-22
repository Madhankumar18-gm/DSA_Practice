# 📅 Daily LeetCode & Data Structures Study Log - November 22, 2026

## 🎯 Day 21 Focus: Binary Search & Advanced Sorting

Today's practice covers **9 comprehensive Binary Search & Advanced Sorting problems** in Java, complete with naive/initial implementations, optimal solutions, comprehensive assertion test suites, and asymptotic complexity analysis.

---

## 💡 Topic Overview & Key Mechanics

1. **Standard & Modified Binary Search**: Identifying sorted halves in rotated arrays and searching monotonic predicates in $O(\log N)$ time.
2. **Binary Search on Answer Space**: Converting feasibility optimization problems (Koko Eating Bananas, Ship Capacity) into monotonic boolean decision problems.
3. **Partition & Divide-and-Conquer Sorting**: Computing cross-array medians in $O(\log(\min(M, N)))$, counting inversions via Merge Sort, and 3-way Dutch National Flag partitioning.

---

## 📝 Problem Summary Table (Day 21 - 9 Problems)

| # | Problem Name | Difficulty | Key Concepts / Pattern | File Link |
|---|---|---|---|---|
| 1 (P175) | **[LeetCode 33] Search in Rotated Sorted Array** | Medium | Modified Binary Search | [SearchInRotatedSortedArray.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-22/SearchInRotatedSortedArray.java) |
| 2 (P176) | **[LeetCode 34] Find First and Last Position of Element in Sorted Array** | Medium | Lower & Upper Bound Binary Search | [FindFirstAndLastPosition.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-22/FindFirstAndLastPosition.java) |
| 3 (P177) | **[LeetCode 74] Search a 2D Matrix** | Medium | Flattened 2D Binary Search | [Search2DMatrix.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-22/Search2DMatrix.java) |
| 4 (P178) | **[LeetCode 162] Find Peak Element** | Medium | Slope Binary Search | [FindPeakElement.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-22/FindPeakElement.java) |
| 5 (P179) | **[LeetCode 875] Koko Eating Bananas** | Medium | Binary Search on Answer | [KokoEatingBananas.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-22/KokoEatingBananas.java) |
| 6 (P180) | **[LeetCode 1011] Capacity To Ship Packages Within D Days** | Medium | Binary Search on Capacity | [CapacityToShipPackages.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-22/CapacityToShipPackages.java) |
| 7 (P181) | **[LeetCode 4] Median of Two Sorted Arrays** | Hard | Binary Search Partitioning | [MedianOfTwoSortedArrays.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-22/MedianOfTwoSortedArrays.java) |
| 8 (P182) | **Count Inversions via Merge Sort** | Medium | Divide & Conquer Merge Sort | [InversionCountMergeSort.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-22/InversionCountMergeSort.java) |
| 9 (P183) | **[LeetCode 75] Sort Colors (Dutch National Flag)** | Medium | 3-Way Partitioning | [SortColorsDutchFlag.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-22/SortColorsDutchFlag.java) |

---

## 🛠️ Verification & Test Suite

All solutions have been verified using inline test harnesses and Java assertions (`java -ea`):
```bash
javac Day21_BinarySearchAndSorting/*.java
java -ea -cp . Day21_BinarySearchAndSorting.SearchInRotatedSortedArray
java -ea -cp . Day21_BinarySearchAndSorting.FindFirstAndLastPosition
java -ea -cp . Day21_BinarySearchAndSorting.Search2DMatrix
java -ea -cp . Day21_BinarySearchAndSorting.FindPeakElement
java -ea -cp . Day21_BinarySearchAndSorting.KokoEatingBananas
java -ea -cp . Day21_BinarySearchAndSorting.CapacityToShipPackages
java -ea -cp . Day21_BinarySearchAndSorting.MedianOfTwoSortedArrays
java -ea -cp . Day21_BinarySearchAndSorting.InversionCountMergeSort
java -ea -cp . Day21_BinarySearchAndSorting.SortColorsDutchFlag
```

All 9 files passed all assertion checks cleanly!
