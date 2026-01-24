// Minimum/Maximum Falling Path Sum (DP-12)

// You have been given an N*M matrix filled with integer numbers,
//  find the maximum sum that can be obtained from a path starting 
// from any cell in the first row into any cell in the last row.
// From a cell in a row, you can move to another cell directly below that row,
//  or diagonally below left or right. So from a particular cell (row, col), 
// we can move in three directions i.e.

// memoization
// Time Complexity: O(M × N)
// Space Complexity: O(M × N) + O(M × N)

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

public class Q12 {

    public static int Findmax(int i, int j, int n, int m, int[][] matrix, int[][] dp) {

        // Out of bounds
        if (j < 0 || j >= m) return (int) -1e9;

        // Base case: first row
        if (i == 0) return matrix[0][j];

        // Memoization check
        if (dp[i][j] != -1) return dp[i][j];

        int up = matrix[i][j] + Findmax(i - 1, j, n, m, matrix, dp);
        int leftDiag = matrix[i][j] + Findmax(i - 1, j - 1, n, m, matrix, dp);
        int rightDiag = matrix[i][j] + Findmax(i - 1, j + 1, n, m, matrix, dp);

        return dp[i][j] = Math.max(up, Math.max(leftDiag, rightDiag));
    }

    public static void main(String[] args) {

        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int n = matrix.length;
        int m = matrix[0].length;

        int[][] dp = new int[n][m];
        // for (int[] row : dp) Arrays.fill(row, -1);

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                dp[i][j]=-1;
            }
        }

        int ans = Integer.MIN_VALUE;

        // Try all columns of last row
        for (int j = 0; j < m; j++) {
            ans = Math.max(ans, Findmax(n - 1, j, n, m, matrix, dp));
        }

        System.out.println(ans); // Output: 18
    }
}
