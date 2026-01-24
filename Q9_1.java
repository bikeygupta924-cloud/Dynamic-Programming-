// Tabulation
// Time Complexity: O(M × N)
// Space Complexity: O(M × N)

public class Q9_1 {

    public static int Findpath(int[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;

        int[][] dp = new int[m][n];

        // If starting cell is blocked
        if (matrix[0][0] == -1) return 0;

        dp[0][0] = 1;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                // Obstacle
                if (matrix[i][j] == -1) {
                    dp[i][j] = 0;
                    continue;
                }

                // Skip start cell (already set)
                if (i == 0 && j == 0) continue;

                int up = 0, left = 0;

                if (i > 0) up = dp[i - 1][j];
                if (j > 0) left = dp[i][j - 1];

                dp[i][j] = up + left;
            }
        }

        return dp[m - 1][n - 1];
    }

    public static void main(String[] args) {

        int[][] matrix = {
            {0, 0, 0},
            {0, -1, 0},
            {0, 0, 0}
        };

        System.out.println(Findpath(matrix));
    }
}
