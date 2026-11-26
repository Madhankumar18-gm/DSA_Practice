# 📅 Daily LeetCode & Data Structures Study Log - November 26, 2026

## 🎯 Day 25 Focus: Disjoint Set Union & Advanced Graphs

Today's practice covers **9 comprehensive Disjoint Set Union & Advanced Graphs problems** in Java, complete with naive/initial implementations, optimal solutions, comprehensive assertion test suites, and asymptotic complexity analysis.

---

## 💡 Topic Overview & Key Mechanics

1. **Union-Find with Path Compression & Union by Rank**: Achieving amortized $O(\alpha(N))$ dynamic connectivity queries across arbitrary equivalence classes.
2. **Implicit Grid & String Equivalence Merging**: Modeling grid sub-triangles, character swap indices, and matrix row-column intersections as Disjoint Set components.
3. **Weighted Graph & Weighted DSU**: Tracking ratio multipliers along graph edges and compressed Union-Find paths for equation evaluation.

---

## 📝 Problem Summary Table (Day 25 - 9 Problems)

| # | Problem Name | Difficulty | Key Concepts / Pattern | File Link |
|---|---|---|---|---|
| 1 (P211) | **[LeetCode 684] Redundant Connection** | Medium | DSU Cycle Detection | [RedundantConnection.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-26/RedundantConnection.java) |
| 2 (P212) | **[LeetCode 721] Accounts Merge** | Medium | Email Equivalence DSU | [AccountsMerge.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-26/AccountsMerge.java) |
| 3 (P213) | **[LeetCode 990] Satisfiability of Equality Equations** | Medium | Two-Pass Equivalence DSU | [SatisfiabilityOfEqualityEquations.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-26/SatisfiabilityOfEqualityEquations.java) |
| 4 (P214) | **[LeetCode 947] Most Stones Removed with Same Row or Column** | Medium | Row-Column Bipartite DSU | [MostStonesRemovedWithSameRowCol.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-26/MostStonesRemovedWithSameRowCol.java) |
| 5 (P215) | **[LeetCode 1319] Number of Operations to Make Network Connected** | Medium | DSU Connected Components | [OperationsToMakeNetworkConnected.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-26/OperationsToMakeNetworkConnected.java) |
| 6 (P216) | **[LeetCode 1202] Smallest String With Swaps** | Medium | DSU Index Component Sorting | [SmallestStringWithSwaps.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-26/SmallestStringWithSwaps.java) |
| 7 (P217) | **[LeetCode 399] Evaluate Division** | Medium | Weighted Graph DFS & Weighted DSU | [EvaluateDivision.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-26/EvaluateDivision.java) |
| 8 (P218) | **[LeetCode 959] Regions Cut By Slashes** | Medium | Upscaled Grid DFS / Triangle Split DSU | [RegionsCutBySlashes.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-26/RegionsCutBySlashes.java) |
| 9 (P219) | **[LeetCode 1971] Find if Path Exists in Graph** | Easy | BFS / DSU Reachability | [FindIfPathExistsInGraph.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-26/FindIfPathExistsInGraph.java) |

---

## 🛠️ Verification & Test Suite

All solutions have been verified using inline test harnesses and Java assertions (`java -ea`):
```bash
javac Day25_DisjointSetUnionAndGraphs/*.java
java -ea -cp . Day25_DisjointSetUnionAndGraphs.RedundantConnection
java -ea -cp . Day25_DisjointSetUnionAndGraphs.AccountsMerge
java -ea -cp . Day25_DisjointSetUnionAndGraphs.SatisfiabilityOfEqualityEquations
java -ea -cp . Day25_DisjointSetUnionAndGraphs.MostStonesRemovedWithSameRowCol
java -ea -cp . Day25_DisjointSetUnionAndGraphs.OperationsToMakeNetworkConnected
java -ea -cp . Day25_DisjointSetUnionAndGraphs.SmallestStringWithSwaps
java -ea -cp . Day25_DisjointSetUnionAndGraphs.EvaluateDivision
java -ea -cp . Day25_DisjointSetUnionAndGraphs.RegionsCutBySlashes
java -ea -cp . Day25_DisjointSetUnionAndGraphs.FindIfPathExistsInGraph
```

All 9 files passed all assertion checks cleanly!
