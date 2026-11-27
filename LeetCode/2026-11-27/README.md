# 📅 Daily LeetCode & Data Structures Study Log - November 27, 2026

## 🎯 Day 26 Focus: Bit Manipulation & Number Theory

Today's practice covers **9 comprehensive Bit Manipulation & Number Theory problems** in Java, complete with naive/initial implementations, optimal solutions, comprehensive assertion test suites, and asymptotic complexity analysis.

---

## 💡 Topic Overview & Key Mechanics

1. **XOR & Bitwise State Machines**: Isolating unique elements using rightmost set bit masks (`xor & -xor`) and modulo-3 bit counters in $O(N)$ time and $O(1)$ space.
2. **Bitwise Arithmetic & Masks**: Implementing addition (`a ^ b` and `(a & b) << 1`), bit reversal, and common prefix range AND without arithmetic operators.
3. **Classical Number Theory**: Computing primes cleanly via Sieve of Eratosthenes in $O(N \log \log N)$ and floating-point powers in $O(\log |N|)$ via binary exponentiation.

---

## 📝 Problem Summary Table (Day 26 - 9 Problems)

| # | Problem Name | Difficulty | Key Concepts / Pattern | File Link |
|---|---|---|---|---|
| 1 (P220) | **[LeetCode 137] Single Number II** | Medium | Bitwise Mod-3 State Machine | [SingleNumberII.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-27/SingleNumberII.java) |
| 2 (P221) | **[LeetCode 260] Single Number III** | Medium | XOR Rightmost Set Bit Partition | [SingleNumberIII.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-27/SingleNumberIII.java) |
| 3 (P222) | **[LeetCode 338] Counting Bits** | Easy | Bitwise Dynamic Programming | [CountingBits.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-27/CountingBits.java) |
| 4 (P223) | **[LeetCode 190] Reverse Bits** | Easy | Bit Shift & Divide-and-Conquer Masks | [ReverseBits.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-27/ReverseBits.java) |
| 5 (P224) | **[LeetCode 201] Bitwise AND of Numbers Range** | Medium | Common Binary Prefix & Kernighan's Trick | [BitwiseAndOfNumbersRange.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-27/BitwiseAndOfNumbersRange.java) |
| 6 (P225) | **[LeetCode 371] Sum of Two Integers** | Medium | Bitwise Half-Adder Circuit | [SumOfTwoIntegers.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-27/SumOfTwoIntegers.java) |
| 7 (P226) | **[LeetCode 29] Divide Two Integers** | Medium | Exponential Bit-Shift Doubling | [DivideTwoIntegers.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-27/DivideTwoIntegers.java) |
| 8 (P227) | **[LeetCode 204] Count Primes (Sieve of Eratosthenes)** | Medium | Sieve of Eratosthenes | [CountPrimesSieve.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-27/CountPrimesSieve.java) |
| 9 (P228) | **[LeetCode 50] Pow(x, n)** | Medium | Binary Exponentiation | [BinaryExponentiationPow.java](file:///c:/Users/gmadh/Desktop/DSA%20Practice/LeetCode/2026-11-27/BinaryExponentiationPow.java) |

---

## 🛠️ Verification & Test Suite

All solutions have been verified using inline test harnesses and Java assertions (`java -ea`):
```bash
javac Day26_BitManipulationAndMath/*.java
java -ea -cp . Day26_BitManipulationAndMath.SingleNumberII
java -ea -cp . Day26_BitManipulationAndMath.SingleNumberIII
java -ea -cp . Day26_BitManipulationAndMath.CountingBits
java -ea -cp . Day26_BitManipulationAndMath.ReverseBits
java -ea -cp . Day26_BitManipulationAndMath.BitwiseAndOfNumbersRange
java -ea -cp . Day26_BitManipulationAndMath.SumOfTwoIntegers
java -ea -cp . Day26_BitManipulationAndMath.DivideTwoIntegers
java -ea -cp . Day26_BitManipulationAndMath.CountPrimesSieve
java -ea -cp . Day26_BitManipulationAndMath.BinaryExponentiationPow
```

All 9 files passed all assertion checks cleanly!
