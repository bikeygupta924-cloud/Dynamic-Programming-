
// ❌ Recursion → slow
// ✅ Memoization → fast
// 🏆 Tabulation → fastest & safest

/*
 * Problem: Climbing Stairs
 *
 * A person needs to climb n stairs.
 * At each step, the person can climb:
 *  - 1 stair
 *  - 2 stairs
 *
 * Task:
 * Count the total number of distinct ways to reach the top.
 *
 * Approach:
 * Tabulation (Bottom-Up Dynamic Programming)
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(n)
 */

public class ClimbingStairs3 {

    // Function to count number of ways to climb n stairs
    public static int Countways(int n) {

        // DP array where:
        // dp[i] = number of ways to climb i stairs
        int dp[] = new int[n + 1];

        // Base Case:
        // There is exactly 1 way to stay at the ground (do nothing)
        dp[0] = 1;

        // Build the solution from 1 stair to n stairs
        for (int i = 1; i <= n; i++) {

            // If only 1 stair, we can only take 1 step
            if (i == 1) {
                // dp[-1] is invalid, so we treat it as 0
                dp[i] = dp[i - 1];
            }
            else {
                // For i >= 2:
                // Ways to reach i = ways to reach (i-1) + ways to reach (i-2)
                dp[i] = dp[i - 1] + dp[i - 2];
            }
        }

        // Final answer stored at dp[n]
        return dp[n];
    }

    public static void main(String[] args) {

        int n = 5;

        // Print total number of ways
        System.out.println(
            "Number of ways to climb " + n + " stairs: " + Countways(n)
        );
    }
}
