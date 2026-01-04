// package Dp.Syllabus;
import java.util.*;

// ❌ Recursion → slow
// ✅ Memoization → fast
// 🏆 Tabulation → fastest & safest

/*
 * Problem: Climbing Stairs
 *
 * A person is standing at the bottom of n stairs.
 * He can climb either:
 *  - 1 stair at a time
 *  - 2 stairs at a time
 *
 * Task:
 * Count the total number of distinct ways to reach the top.
 *
 * Approach:
 * Recursion + Memoization (Top-Down Dynamic Programming)
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(n) -> DP array + recursion stack
 */

public class ClimbingStairs2 {

    // Function to count number of ways to climb n stairs
    public static int Countways(int n, int ways[]) {

        // Base Case 1:
        // If n == 0, we have reached the top successfully
        // Count this as 1 valid way
        if (n == 0) {
            return 1;
        }

        // Base Case 2:
        // If n < 0, this path is invalid
        // No way to climb negative stairs
        if (n < 0) {
            return 0;
        }

        // If the result for this stair count is already computed,
        // return it to avoid recomputation
        if (ways[n] != -1) {
            return ways[n];
        }

        // Recursive Relation:
        // Total ways = ways from (n-1) stairs + ways from (n-2) stairs
        ways[n] = Countways(n - 1, ways) + Countways(n - 2, ways);

        // Store and return the result
        return ways[n];
    }

    public static void main(String[] args) {

        int n = 5;

        /*
         * Examples:
         * n = 3 → 3 ways
         * (1+1+1, 1+2, 2+1)
         *
         * n = 4 → 5 ways
         * (1+1+1+1, 1+1+2, 1+2+1, 2+1+1, 2+2)
         */

        // DP array to store results from 0 to n
        // Size is n+1 because we include stair 0
        int[] ways = new int[n + 1];

        // Initialize all values with -1 (uncomputed state)
        Arrays.fill(ways, -1);

        // Print the total number of ways
        System.out.println(
            "Number of ways to climb " + n + " stairs: " + Countways(n, ways)
        );
    }
}
