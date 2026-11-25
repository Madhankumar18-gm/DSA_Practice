# 📅 Daily LeetCode & Data Structures Study Log - November 25, 2026

## 🎯 Day 24 Focus: Shortest Path Algorithms & Minimum Spanning Tree

Today's practice covers **9 comprehensive Shortest Path Algorithms & Minimum Spanning Tree problems** in Java, complete with naive/initial implementations, optimal solutions, comprehensive assertion test suites, and asymptotic complexity analysis.

---

## 💡 Topic Overview & Key Mechanics

1. **Single-Source & Bounded-Hop Shortest Paths**: Applying Dijkstra's Priority Queue for non-negative edge weights and Bellman-Ford / level-limited BFS for $K$-stop constraints.
2. **All-Pairs Shortest Paths (Floyd-Warshall)**: Computing transitive shortest distances in $O(V^3)$ time for dense or small-vertex graphs.
3. **Minimum Spanning Trees (Prim's & Kruskal's)**: Connecting all vertices at minimum total edge weight via greedy cut properties and Disjoint Set Union.

---

## 📝 Problem Summary Table (Day 24 - 9 Problems)

| # | Problem Name | Difficulty | Key Concepts / Pattern | File Link |
|---|---|---|---|---|
| 1 (P202) | **[LeetCode 1631] Path With Minimum Effort** | Medium | Dijkstra's Min-Max / Binary Search + BFS | [PathWithMinimumEffort.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-25/PathWithMinimumEffort.java) |
| 2 (P203) | **[LeetCode 787] Cheapest Flights Within K Stops** | Medium | Bellman-Ford & Bounded BFS | [CheapestFlightsWithinKStops.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-25/CheapestFlightsWithinKStops.java) |
| 3 (P204) | **[LeetCode 1334] Find the City With the Smallest Number of Neighbors** | Medium | Floyd-Warshall All-Pairs Shortest Path | [FindCityWithSmallestNeighbors.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-25/FindCityWithSmallestNeighbors.java) |
| 4 (P205) | **[LeetCode 1584] Min Cost to Connect All Points** | Medium | Prim's & Kruskal's MST | [MinCostToConnectAllPoints.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-25/MinCostToConnectAllPoints.java) |
| 5 (P206) | **[LeetCode 778] Swim in Rising Water** | Hard | Dijkstra Min-Heap / Binary Search DFS | [SwimInRisingWater.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-25/SwimInRisingWater.java) |
| 6 (P207) | **[LeetCode 1514] Path with Maximum Probability** | Medium | Bellman-Ford & Max-Heap Dijkstra | [PathWithMaximumProbability.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-25/PathWithMaximumProbability.java) |
| 7 (P208) | **[LeetCode 1091] Shortest Path in Binary Matrix** | Medium | 8-Directional Grid BFS | [ShortestPathInBinaryMatrix.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-25/ShortestPathInBinaryMatrix.java) |
| 8 (P209) | **[LeetCode 1976] Number of Ways to Arrive at Destination** | Medium | Dijkstra Shortest Path Counting | [NumberOfWaysToArriveAtDestination.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-25/NumberOfWaysToArriveAtDestination.java) |
| 9 (P210) | **[LeetCode 1135] Connecting Cities With Minimum Cost** | Medium | Kruskal's & Prim's MST | [ConnectingCitiesWithMinimumCost.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-25/ConnectingCitiesWithMinimumCost.java) |

---

## 🛠️ Verification & Test Suite

All solutions have been verified using inline test harnesses and Java assertions (`java -ea`):
```bash
javac Day24_ShortestPathsAndMST/*.java
java -ea -cp . Day24_ShortestPathsAndMST.PathWithMinimumEffort
java -ea -cp . Day24_ShortestPathsAndMST.CheapestFlightsWithinKStops
java -ea -cp . Day24_ShortestPathsAndMST.FindCityWithSmallestNeighbors
java -ea -cp . Day24_ShortestPathsAndMST.MinCostToConnectAllPoints
java -ea -cp . Day24_ShortestPathsAndMST.SwimInRisingWater
java -ea -cp . Day24_ShortestPathsAndMST.PathWithMaximumProbability
java -ea -cp . Day24_ShortestPathsAndMST.ShortestPathInBinaryMatrix
java -ea -cp . Day24_ShortestPathsAndMST.NumberOfWaysToArriveAtDestination
java -ea -cp . Day24_ShortestPathsAndMST.ConnectingCitiesWithMinimumCost
```

All 9 files passed all assertion checks cleanly!
