# 📅 Daily LeetCode & Data Structures Study Log - November 24, 2026

## 🎯 Day 23 Focus: Topological Sort & Directed Acyclic Graphs

Today's practice covers **9 comprehensive Topological Sort & Directed Acyclic Graphs problems** in Java, complete with naive/initial implementations, optimal solutions, comprehensive assertion test suites, and asymptotic complexity analysis.

---

## 💡 Topic Overview & Key Mechanics

1. **Kahn's Algorithm (BFS In-Degree Topological Sort)**: Tracking `indegree[v] == 0` in a FIFO queue to construct valid dependency orderings and detect cycles in $O(V + E)$ time.
2. **DFS Post-Order & Three-Color State**: Differentiating unvisited (`0`), active stack (`1`), and permanently safe (`2`) nodes for cycle detection and safe-state resolution.
3. **DAG Dynamic Programming & Centroids**: Propagating longest paths, ancestor sets, and trimming graph leaves simultaneously to locate tree centroids.

---

## 📝 Problem Summary Table (Day 23 - 9 Problems)

| # | Problem Name | Difficulty | Key Concepts / Pattern | File Link |
|---|---|---|---|---|
| 1 (P193) | **[LeetCode 210] Course Schedule II** | Medium | Kahn's BFS & DFS Post-Order | [CourseScheduleII.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-24/CourseScheduleII.java) |
| 2 (P194) | **[LeetCode 269] Alien Dictionary** | Hard | Graph Edge Extraction + Kahn's BFS | [AlienDictionary.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-24/AlienDictionary.java) |
| 3 (P195) | **[LeetCode 802] Find Eventual Safe States** | Medium | Three-Color DFS / Reverse Kahn's | [FindEventualSafeStates.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-24/FindEventualSafeStates.java) |
| 4 (P196) | **[LeetCode 310] Minimum Height Trees** | Medium | Topological Leaf Trimming | [MinimumHeightTrees.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-24/MinimumHeightTrees.java) |
| 5 (P197) | **[LeetCode 1136] Parallel Courses** | Medium | Level-Order Kahn's BFS | [ParallelCourses.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-24/ParallelCourses.java) |
| 6 (P198) | **[LeetCode 329] Longest Increasing Path in a Matrix** | Hard | 2D Grid DAG DFS + Memoization | [LongestIncreasingPathInMatrix.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-24/LongestIncreasingPathInMatrix.java) |
| 7 (P199) | **[LeetCode 444] Sequence Reconstruction** | Medium | Unique Topological Order Check | [SequenceReconstruction.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-24/SequenceReconstruction.java) |
| 8 (P200) | **[LeetCode 2192] All Ancestors of a Node in a Directed Acyclic Graph** | Medium | DFS Propagation & Topo Sort Sets | [AllAncestorsOfNodeInDAG.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-24/AllAncestorsOfNodeInDAG.java) |
| 9 (P201) | **[LeetCode 851] Loud and Rich** | Medium | DAG Minimum Propagation (DFS & Kahn's) | [LoudAndRich.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-24/LoudAndRich.java) |

---

## 🛠️ Verification & Test Suite

All solutions have been verified using inline test harnesses and Java assertions (`java -ea`):
```bash
javac Day23_TopologicalSortAndDAG/*.java
java -ea -cp . Day23_TopologicalSortAndDAG.CourseScheduleII
java -ea -cp . Day23_TopologicalSortAndDAG.AlienDictionary
java -ea -cp . Day23_TopologicalSortAndDAG.FindEventualSafeStates
java -ea -cp . Day23_TopologicalSortAndDAG.MinimumHeightTrees
java -ea -cp . Day23_TopologicalSortAndDAG.ParallelCourses
java -ea -cp . Day23_TopologicalSortAndDAG.LongestIncreasingPathInMatrix
java -ea -cp . Day23_TopologicalSortAndDAG.SequenceReconstruction
java -ea -cp . Day23_TopologicalSortAndDAG.AllAncestorsOfNodeInDAG
java -ea -cp . Day23_TopologicalSortAndDAG.LoudAndRich
```

All 9 files passed all assertion checks cleanly!
