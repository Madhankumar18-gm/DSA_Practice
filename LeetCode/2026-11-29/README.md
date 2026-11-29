# 📅 Daily LeetCode & Data Structures Study Log - November 29, 2026

## 🎯 Day 28 Focus: Dynamic Programming on Strings & Trees

Today's practice covers **9 comprehensive Dynamic Programming on Strings & Trees problems** in Java, complete with naive/initial implementations, optimal solutions, comprehensive assertion test suites, and asymptotic complexity analysis.

---

## 💡 Topic Overview & Key Mechanics

1. **String Segmentation & Matching DP**: Transitioning 2D character alignment recurrences (`dp[i][j]`) for Wildcards (`*`, `?`), Regex (`*`, `.`), Interleaving, and Subsequence counting into rolling 1D arrays.
2. **1D Linear State Transitions**: Solving Word Break and Decode Ways via dictionary prefix cuts and two-state rolling sums in $O(N)$ space/time.
3. **Tree DP (Post-Order State Pairs)**: Returning local rob/skip pairs and single-branch gains from subtrees while updating global cross-node optimums in $O(N)$ time.

---

## 📝 Problem Summary Table (Day 28 - 9 Problems)

| # | Problem Name | Difficulty | Key Concepts / Pattern | File Link |
|---|---|---|---|---|
| 1 (P238) | **[LeetCode 139] Word Break** | Medium | String Partition 1D DP | [WordBreakDP.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-29/WordBreakDP.java) |
| 2 (P239) | **[LeetCode 91] Decode Ways** | Medium | Fibonacci-Style Conditional 1D DP | [DecodeWaysDP.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-29/DecodeWaysDP.java) |
| 3 (P240) | **[LeetCode 115] Distinct Subsequences** | Hard | 2D / Rolling 1D Subsequence Matching DP | [DistinctSubsequences.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-29/DistinctSubsequences.java) |
| 4 (P241) | **[LeetCode 97] Interleaving String** | Medium | 2D Grid String DP | [InterleavingString.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-29/InterleavingString.java) |
| 5 (P242) | **[LeetCode 44] Wildcard Matching** | Hard | 2D Matching DP & Greedy Star Pointer | [WildcardMatchingDP.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-29/WildcardMatchingDP.java) |
| 6 (P243) | **[LeetCode 10] Regular Expression Matching** | Hard | Regex Pattern 2D DP | [RegularExpressionMatching.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-29/RegularExpressionMatching.java) |
| 7 (P244) | **[LeetCode 337] House Robber III** | Medium | Tree Post-Order State Pair DP | [HouseRobberIII.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-29/HouseRobberIII.java) |
| 8 (P245) | **[LeetCode 124] Binary Tree Maximum Path Sum** | Hard | Tree Post-Order Global Path DP | [BinaryTreeMaximumPathSum.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-29/BinaryTreeMaximumPathSum.java) |
| 9 (P246) | **[LeetCode 516] Longest Palindromic Subsequence** | Medium | Interval / Reverse 1D String DP | [LongestPalindromicSubsequence.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-29/LongestPalindromicSubsequence.java) |

---

## 🛠️ Verification & Test Suite

All solutions have been verified using inline test harnesses and Java assertions (`java -ea`):
```bash
javac Day28_DPOnStringsAndTrees/*.java
java -ea -cp . Day28_DPOnStringsAndTrees.WordBreakDP
java -ea -cp . Day28_DPOnStringsAndTrees.DecodeWaysDP
java -ea -cp . Day28_DPOnStringsAndTrees.DistinctSubsequences
java -ea -cp . Day28_DPOnStringsAndTrees.InterleavingString
java -ea -cp . Day28_DPOnStringsAndTrees.WildcardMatchingDP
java -ea -cp . Day28_DPOnStringsAndTrees.RegularExpressionMatching
java -ea -cp . Day28_DPOnStringsAndTrees.HouseRobberIII
java -ea -cp . Day28_DPOnStringsAndTrees.BinaryTreeMaximumPathSum
java -ea -cp . Day28_DPOnStringsAndTrees.LongestPalindromicSubsequence
```

All 9 files passed all assertion checks cleanly!
