

// TABULATION
// Time complexity: O(N*N)
// Space Complexity: O(N*N)

import java.util.*;

public class Q11_1{

    public static int minimumPathSum(int[][] triangle) {

        int n = triangle.length;
        int[][] dp = new int[n][n];

        // Copy last row of triangle into dp
        for (int j = 0; j < n; j++) {
            dp[n - 1][j] = triangle[n - 1][j];
        }

        // Build the dp table from bottom to top
        for (int i = n - 2; i >= 0; i--) {
            for (int j = 0; j <= i; j++) {
                dp[i][j] = triangle[i][j]
                        + Math.min(dp[i + 1][j], dp[i + 1][j + 1]);
            }
        }

        return dp[0][0];
    }

    public static void main(String[] args) {

        int[][] triangle = {
            {1},
            {2, 3},
            {3, 6, 7},
            {8, 9, 6, 10}
        };

        System.out.println(minimumPathSum(triangle));
    }
}
