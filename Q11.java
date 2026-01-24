
// Minimum path sum in Triangular Grid (DP 11)

// You are given a triangular array/list 'TRIANGLE'. Your task is to return 
// the minimum path sum! to reach from the top to the bottom row.
// The triangle array will have N rows and the i-th row, where 0 <= i < N will have i + 1 elements.
// You can move only to the adjacent number of row below each step. 
// For example, if you are at index j in row i, then you can move to i or i + 1 
// index in row j + 1 in each step.

// memoization

import java.util.*;

public class Q11 {

    public static int minimumPathSumUtil(int i, int j, int[][] triangle, int n, int[][] dp) {

        // Base case: last row
        if (i == n - 1) {
            return triangle[i][j];
        }

        // Memoization check
        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        // Move down
        int down = triangle[i][j] + minimumPathSumUtil(i + 1, j, triangle, n, dp);

        // Move diagonal
        int diagonal = triangle[i][j] + minimumPathSumUtil(i + 1, j + 1, triangle, n, dp);

        // Store and return minimum
        return dp[i][j] = Math.min(down, diagonal);
    }

    public static void main(String[] args) {

        int[][] triangle = {
            {1},
            {2, 3},
            {3, 6, 7},
            {8, 9, 6, 10}
        };

        int n = triangle.length;
        int[][] dp = new int[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }

        System.out.println(minimumPathSumUtil(0, 0, triangle, n, dp));
    }
}
