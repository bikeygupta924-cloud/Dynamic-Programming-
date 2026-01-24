
// Minimum Path Sum In a Grid (DP 10)

// Ninjaland is a country in the shape of a 2-Dimensional grid 'GRID', with 'N' rows and 'M' columns.
//  Each point in the grid has some cost associated with it.
// Find a path from top left i.e. (0, O) to the bottom right i.e.
//  ('N' - 1, 'M' - 1) which minimizes the sum of the cost of all the numbers along the path.
//  You need to tell the minimum sum of that path.

// Memoization 
// Time Complexity: O(M × N)
// Space Complexity: O(M × N) + O(M + N)

// invalid paths return -1e9, so:
// ✔ Valid paths always win
// ✔ Invalid paths are ignored automatically

// | Thing    | Reason                    |         |                      |
// | -------- | ------------------------- | ------- | -------------------- |
// | `j < 0   |                           | j >= m` | Column out of matrix |
// | `-1e9`   | Acts like **−∞**          |         |                      |
// | Prevents | Choosing invalid paths    |         |                      |
// | Used in  | **Maximum** path problems |         |                      |

import java.util.*;

public class Q10 {

    public static int Findpath(int i, int j, int[][] matrix, int[][] dp) {

        // Out of bounds → invalid path
        if (i < 0 || j < 0) return (int) 1e9;
        // Base case
        if (i == 0 && j == 0) return matrix[0][0];
        // Memoization check
        if (dp[i][j] != -1) return dp[i][j];
        int up = matrix[i][j] + Findpath(i - 1, j, matrix, dp);
        int left = matrix[i][j] + Findpath(i, j - 1, matrix, dp);
        dp[i][j] = Math.min(up, left);
        return dp[i][j];
    }

    // Tabulation
    // Time Complexity: O(M × N)
    // Space Complexity: O(M × N)

    public static int Findpath(int[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;

        int[][] dp = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 && j == 0) dp[i][j] = matrix[i][j];
                else {
                    int up = matrix[i][j];
                    if (i > 0) up += dp[i - 1][j];
                    else up += (int) 1e9;

                    int left = matrix[i][j];
                    if (j > 0) left += dp[i][j - 1];
                    else left += (int) 1e9;

                    dp[i][j] = Math.min(up, left);
                }
            }
        }

        return dp[m - 1][n - 1];
    }


    public static void main(String[] args) {

        int[][] matrix = {
            {2, 4, 6},
            {3, 5, 1},
            {2, 8, 9}
        };

        int m = matrix.length;
        int n = matrix[0].length;

        int[][] dp = new int[m][n];

        // Initialize dp with -1
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j] = -1;
            }
        }

        System.out.println(Findpath(m - 1, n - 1, matrix, dp));

        System.out.println(Findpath(matrix));
    }
}
