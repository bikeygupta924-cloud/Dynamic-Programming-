
// Questions : Maximum sum of non-adjacent elements

// You are given an array/list of 'N' integers.
//  You are supposed to return the maximum sum of the subsequence with
//  the constraint that no Iwo elements are adjacent in the given array/list.

package Tuf;
import java.util.*;

public class Q5 {

    // Memoization approach
    // Time Complexity: O(N)
    // Space Complexity: O(N) + recursion stack

    public static int nonAdjacent(int idx, int value[], int dp[]) {

        // Base cases
        if (idx == 0) return value[0];
        if (idx < 0) return 0;

        // If already computed
        if (dp[idx] != -1) {
            return dp[idx];
        }

        // Pick current element
        int pick = value[idx] + nonAdjacent(idx - 2, value, dp);

        // Do not pick current element
        int notPick = nonAdjacent(idx - 1, value, dp);

        // Store and return result
        return dp[idx] = Math.max(pick, notPick);
    }

// Tabulation approach
// Time Complexity: O(N)
// Space Complexity: O(N)

public static int nonAdjacent1(int value[]) {
    int n = value.length;

    if (n == 0) return 0;
    if (n == 1) return value[0];

    int dp[] = new int[n];

    // Base cases
    dp[0] = value[0];
    dp[1] = Math.max(value[0], value[1]);

    // Fill dp array
    for (int i = 2; i < n; i++) {
        int pick = value[i] + dp[i - 2];
        int notPick = dp[i - 1];
        dp[i] = Math.max(pick, notPick);
    }

    return dp[n - 1];
}

    public static void main(String[] args) {
        int value[] = {10, 3, 20, 40};
        int n = value.length;

// memoization
        int dp[] = new int[n];
        Arrays.fill(dp, -1);
        System.out.println(nonAdjacent(n - 1, value, dp));
        
// Tabulation
        System.out.println(nonAdjacent1(value));
    }
}
