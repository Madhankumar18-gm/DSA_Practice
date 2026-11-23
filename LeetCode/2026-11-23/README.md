# 📅 Daily LeetCode & Data Structures Study Log - November 23, 2026

## 🎯 Day 22 Focus: Sliding Window & Two Pointers

Today's practice covers **9 comprehensive Sliding Window & Two Pointers problems** in Java, complete with naive/initial implementations, optimal solutions, comprehensive assertion test suites, and asymptotic complexity analysis.

---

## 💡 Topic Overview & Key Mechanics

1. **Variable-Size Sliding Window**: Expanding `right` to capture validity and shrinking `left` greedily to optimize minimum or maximum window lengths in $O(N)$ time.
2. **AtMost(K) Decomposition**: Reducing exact-$K$ distinct element subarrays into $\text{AtMost}(K) - \text{AtMost}(K - 1)$ sliding window passes.
3. **Converging Two Pointers**: Eliminating nested loops in sorted or bounded arrays (3Sum, Container With Most Water) down to optimal linear/quadratic bounds.

---

## 📝 Problem Summary Table (Day 22 - 9 Problems)

| # | Problem Name | Difficulty | Key Concepts / Pattern | File Link |
|---|---|---|---|---|
| 1 (P184) | **[LeetCode 76] Minimum Window Substring** | Hard | Variable Sliding Window | [MinimumWindowSubstring.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-23/MinimumWindowSubstring.java) |
| 2 (P185) | **[LeetCode 424] Longest Repeating Character Replacement** | Medium | Sliding Window Max Frequency | [LongestRepeatingCharacterReplacement.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-23/LongestRepeatingCharacterReplacement.java) |
| 3 (P186) | **[LeetCode 567] Permutation in String** | Medium | Fixed Sliding Window | [PermutationInString.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-23/PermutationInString.java) |
| 4 (P187) | **[LeetCode 904] Fruit Into Baskets** | Medium | At Most 2 Distinct Sliding Window | [FruitIntoBaskets.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-23/FruitIntoBaskets.java) |
| 5 (P188) | **[LeetCode 1004] Max Consecutive Ones III** | Medium | Sliding Window Zero Budget | [MaxConsecutiveOnesIII.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-23/MaxConsecutiveOnesIII.java) |
| 6 (P189) | **[LeetCode 992] Subarrays with K Different Integers** | Hard | AtMost(K) - AtMost(K-1) | [SubarraysWithKDifferentIntegers.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-23/SubarraysWithKDifferentIntegers.java) |
| 7 (P190) | **[LeetCode 11] Container With Most Water** | Medium | Greedy Converging Two Pointers | [ContainerWithMostWater.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-23/ContainerWithMostWater.java) |
| 8 (P191) | **[LeetCode 15] 3Sum** | Medium | Sorting + Two Pointers | [ThreeSumSortedPointers.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-23/ThreeSumSortedPointers.java) |
| 9 (P192) | **[LeetCode 209 Var] Minimum Size Subarray Sum / Prefix Window** | Medium | Shrinking Sliding Window / Binary Search Prefix | [LongestSubarrayWithSumAtMostK.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-23/LongestSubarrayWithSumAtMostK.java) |

---

## 🛠️ Verification & Test Suite

All solutions have been verified using inline test harnesses and Java assertions (`java -ea`):
```bash
javac Day22_SlidingWindowAndTwoPointers/*.java
java -ea -cp . Day22_SlidingWindowAndTwoPointers.MinimumWindowSubstring
java -ea -cp . Day22_SlidingWindowAndTwoPointers.LongestRepeatingCharacterReplacement
java -ea -cp . Day22_SlidingWindowAndTwoPointers.PermutationInString
java -ea -cp . Day22_SlidingWindowAndTwoPointers.FruitIntoBaskets
java -ea -cp . Day22_SlidingWindowAndTwoPointers.MaxConsecutiveOnesIII
java -ea -cp . Day22_SlidingWindowAndTwoPointers.SubarraysWithKDifferentIntegers
java -ea -cp . Day22_SlidingWindowAndTwoPointers.ContainerWithMostWater
java -ea -cp . Day22_SlidingWindowAndTwoPointers.ThreeSumSortedPointers
java -ea -cp . Day22_SlidingWindowAndTwoPointers.LongestSubarrayWithSumAtMostK
```

All 9 files passed all assertion checks cleanly!
