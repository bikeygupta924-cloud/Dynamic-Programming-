package Tuf;

// Question: Frog Jump with K Distance (Memoization)

// 📌 Time & Space Complexity
// Time Complexity: O(n × k)
// Space Complexity: O(n) (dp array + recursion stack)

import java.util.*;

public class Q4 {

    public static int FrogJump(int i, int height[], int dp[], int k) {

        // Base case
        if (i == 0) return 0;

        // If already computed
        if (dp[i] != -1) {
            return dp[i];
        }

        int minEnergy = Integer.MAX_VALUE;

        // Try all jumps from 1 to k
        for (int j = 1; j <= k; j++) {
            if (i - j >= 0) {
                int jumpEnergy =
                        FrogJump(i - j, height, dp, k)
                        + Math.abs(height[i] - height[i - j]);

                minEnergy = Math.min(minEnergy, jumpEnergy);
            }
        }

        // Store and return
        dp[i] = minEnergy;
        return dp[i];
    }

    public static void main(String[] args) {

        int[] height = {10, 20, 30, 10};
        int n = height.length;
        int k = 2;

        int dp[] = new int[n];
        Arrays.fill(dp, -1);

        System.out.println(FrogJump(n - 1, height, dp, k));
    }
}
