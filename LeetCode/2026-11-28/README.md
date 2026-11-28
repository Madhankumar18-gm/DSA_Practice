# 📅 Daily LeetCode & Data Structures Study Log - November 28, 2026

## 🎯 Day 27 Focus: Intervals & Advanced Greedy

Today's practice covers **9 comprehensive Intervals & Advanced Greedy problems** in Java, complete with naive/initial implementations, optimal solutions, comprehensive assertion test suites, and asymptotic complexity analysis.

---

## 💡 Topic Overview & Key Mechanics

1. **Interval Scheduling & Merging**: Sorting intervals by end time for greedy maximum non-overlapping selection, or by start time for linear insertion and intersection.
2. **Sweep-Line & Difference Arrays**: Tracking concurrent capacity/rooms using Chronological Ordering two-pointers, Min-Heaps, and $O(T)$ prefix difference arrays.
3. **Two-Pass & Farthest-Reach Greedy**: Solving bidirectional neighbor constraints (Candy) and BFS-level range jumps (Jump Game II) in strictly $O(N)$ time and $O(1)$ auxiliary space.

---

## 📝 Problem Summary Table (Day 27 - 9 Problems)

| # | Problem Name | Difficulty | Key Concepts / Pattern | File Link |
|---|---|---|---|---|
| 1 (P229) | **[LeetCode 57] Insert Interval** | Medium | Three-Phase Linear Interval Merge | [InsertInterval.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-28/InsertInterval.java) |
| 2 (P230) | **[LeetCode 435] Non-overlapping Intervals** | Medium | Greedy Interval Scheduling by End Time | [NonOverlappingIntervals.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-28/NonOverlappingIntervals.java) |
| 3 (P231) | **[LeetCode 452] Minimum Number of Arrows to Burst Balloons** | Medium | Overflow-Safe Interval Intersection Greedy | [MinimumArrowsToBurstBalloons.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-28/MinimumArrowsToBurstBalloons.java) |
| 4 (P232) | **[LeetCode 253] Meeting Rooms II** | Medium | Min-Heap & Chronological Two-Pointer Sweep | [MeetingRoomsII.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-28/MeetingRoomsII.java) |
| 5 (P233) | **[LeetCode 1094] Car Pooling** | Medium | Difference Array & TreeMap Sweep | [CarPooling.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-28/CarPooling.java) |
| 6 (P234) | **[LeetCode 45] Jump Game II** | Medium | Greedy BFS Window Levels | [JumpGameII.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-28/JumpGameII.java) |
| 7 (P235) | **[LeetCode 763] Partition Labels** | Medium | Last-Occurrence Greedy Partition | [PartitionLabels.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-28/PartitionLabels.java) |
| 8 (P236) | **[LeetCode 135] Candy** | Hard | Two-Pass Greedy & Peak-Valley Slope | [CandyDistribution.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-28/CandyDistribution.java) |
| 9 (P237) | **Minimum Platforms Required for Trains** | Medium | Arrival-Departure Sweep-Line Greedy | [MinimumPlatformsRequired.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-28/MinimumPlatformsRequired.java) |

---

## 🛠️ Verification & Test Suite

All solutions have been verified using inline test harnesses and Java assertions (`java -ea`):
```bash
javac Day27_IntervalsAndGreedy/*.java
java -ea -cp . Day27_IntervalsAndGreedy.InsertInterval
java -ea -cp . Day27_IntervalsAndGreedy.NonOverlappingIntervals
java -ea -cp . Day27_IntervalsAndGreedy.MinimumArrowsToBurstBalloons
java -ea -cp . Day27_IntervalsAndGreedy.MeetingRoomsII
java -ea -cp . Day27_IntervalsAndGreedy.CarPooling
java -ea -cp . Day27_IntervalsAndGreedy.JumpGameII
java -ea -cp . Day27_IntervalsAndGreedy.PartitionLabels
java -ea -cp . Day27_IntervalsAndGreedy.CandyDistribution
java -ea -cp . Day27_IntervalsAndGreedy.MinimumPlatformsRequired
```

All 9 files passed all assertion checks cleanly!
