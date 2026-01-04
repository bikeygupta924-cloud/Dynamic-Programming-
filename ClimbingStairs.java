// package Dp.Syllabus;

// ❌ Recursion → slow
// ✅ Memoization → fast
// 🏆 Tabulation → fastest & safest

/*
 * Problem: Climbing Stairs
 *
 * You are given n stairs.
 * A person can climb either:
 *  - 1 stair at a time
 *  - 2 stairs at a time
 *
 * Task:
 * Count the total number of distinct ways to reach the top.
 *
 * This is a pure recursive (brute-force) approach.
 *
 * Time Complexity:  O(2^n)
 * Space Complexity: O(n) -> recursion stack
 */


public class ClimbingStairs {

    // Recursive function to count ways to climb n stairs
    public static int ClimbingStair(int n) {

        // Base Case 1:
        // If n == 0, it means we have reached the top successfully
        // Count this as 1 valid way
        if (n == 0) {
            return 1;
        }

        // Base Case 2:
        // If n < 0, it means this path is invalid
        // (we stepped beyond the starting point)
        if (n < 0) {
            return 0;
        }

        // Recursive Case:
        // Total ways = ways by taking 1 step + ways by taking 2 steps
        return ClimbingStair(n - 1) + ClimbingStair(n - 2);
    }

    public static void main(String[] args) {

        int n = 5;

        /*
         * Example:
         * n = 3 → 3 ways
         * (1+1+1, 1+2, 2+1)
         *
         * n = 4 → 5 ways
         * (1+1+1+1, 1+1+2, 1+2+1, 2+1+1, 2+2)
         */

        // Print the total number of ways
        System.out.println(
            "Number of ways to climb " + n + " stairs: " + ClimbingStair(n)
        );
    }
}