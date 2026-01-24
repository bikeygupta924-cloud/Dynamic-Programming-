package Tuf;

import java.util.*;

public class Q1 {

    // Memoization (Top-Down DP)
    // Time Complexity: O(n)
    // Space Complexity: O(n)
    public static int Fibonacci(int n, int[] dp) {
        if (n <= 1) {
            return n;
        }

        if (dp[n] != -1) {
            return dp[n];
        }

        dp[n] = Fibonacci(n - 1, dp) + Fibonacci(n - 2, dp);
        return dp[n];
    }

    // Tabulation (Bottom-Up DP)
    // Time Complexity: O(n)
    // Space Complexity: O(n)
    public static int Fibonacci1(int n) {
        if (n <= 1) return n;

        int[] dp = new int[n + 1];
        dp[0] = 0;
        dp[1] = 1;

        for (int j = 2; j <= n; j++) {
            dp[j] = dp[j - 1] + dp[j - 2];
        }

        return dp[n];
    }

    public static void main(String[] args) {
        int n = 5;

        // Memoization
        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);
        System.out.println("Memoization: " + Fibonacci(n, dp));

        // Tabulation
        System.out.println("Tabulation: " + Fibonacci1(n));
    }
}
