package Tuf;
// Questions  Frog Jump

// There is a frog on the 1st step of an N stairs long staircase. The frog wants to reach the Nth stair.
// HEIGHT[i] is tile height of the (i+1)th stair.If Frog jumps from ith to jth stair, the energy lost in the jump
// is given by |HEIGHT[i-1] - HEIGHTü-1] |.In the Frog is on ith staircase, he can jump either to (i+1) th
// stair or to (i+2)th stair. Your task is to find the minimum total energy used by the frog to reach from 1st
// stair to Nth stair.
import java.util.*;

public class Q3 {

// Approach:
// Recursion + Memoization (Top-Down Dynamic Programming)

    public static int minEnergy(int i, int[] height, int[] dp) {
        // Base case: first stair
        if (i == 0) {
            return 0;
        }

        // If already computed
        if (dp[i] != -1) {
            return dp[i];
        }

        // Jump from (i-1)th stair
        int oneStep = minEnergy(i - 1, height, dp)
                + Math.abs(height[i] - height[i - 1]);

        int twoStep = Integer.MAX_VALUE; // 

        // Jump from (i-2)th stair (if possible)
        if (i > 1) {
            twoStep = minEnergy(i - 2, height, dp)
                    + Math.abs(height[i] - height[i - 2]);
        }

        // Store and return minimum energy
        dp[i] = Math.min(oneStep, twoStep);
        return dp[i];
    }

// Tabulation Approach : Bottom-Up Dynamic Programming

public static int minEnergy1(int[] height) {
    int n = height.length;

    int[] dp1 = new int[n];

    // Base case
    dp1[0] = 0;

    for (int i = 1; i < n; i++) {

        // One step jump
        int oneStep = dp1[i - 1]
                + Math.abs(height[i] - height[i - 1]);

        int twoStep = Integer.MAX_VALUE;

        // Two step jump (only if possible)
        if (i > 1) {
            twoStep = dp1[i - 2]
                    + Math.abs(height[i] - height[i - 2]);
        }

        // Store minimum energy
        dp1[i] = Math.min(oneStep, twoStep);
    }

    return dp1[n - 1];
}


    public static void main(String[] args) {
        int[] height = {10, 20, 30, 10};

// Approach:
// Recursion + Memoization (Top-Down Dynamic Programming)
        int n = height.length;
        int[] dp = new int[n];
        Arrays.fill(dp, -1);
        System.out.println("Minimum Energy: " + minEnergy(n - 1, height, dp));

// Tabulation Approach : Bottom up
        System.out.println(minEnergy1(height));

    }
}