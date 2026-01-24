
// Tabulation Approach

public class Q13_Tabulation {

    public static int maxChocolates(int[][] matrix) {

        int n = matrix.length;
        int m = matrix[0].length;

        // dp[row][col1][col2]
        int[][][] dp = new int[n][m][m];

        // 🔹 BASE CASE (last row)
        for (int j1 = 0; j1 < m; j1++) {
            for (int j2 = 0; j2 < m; j2++) {

                if (j1 == j2)
                    dp[n - 1][j1][j2] = matrix[n - 1][j1];
                else
                    dp[n - 1][j1][j2] =
                            matrix[n - 1][j1] + matrix[n - 1][j2];
            }
        }

        // 🔹 Fill DP table from bottom to top
        for (int i = n - 2; i >= 0; i--) {

            for (int j1 = 0; j1 < m; j1++) {
                for (int j2 = 0; j2 < m; j2++) {

                    int maxi = (int) -1e9;

                    // Try all 9 combinations of moves
                    for (int di = -1; di <= 1; di++) {
                        for (int dj = -1; dj <= 1; dj++) {

                            int nj1 = j1 + di;
                            int nj2 = j2 + dj;

                            // Boundary check
                            if (nj1 >= 0 && nj1 < m && nj2 >= 0 && nj2 < m) {

                                int value;

                                if (j1 == j2)
                                    value = matrix[i][j1];
                                else
                                    value = matrix[i][j1] + matrix[i][j2];

                                value += dp[i + 1][nj1][nj2];
                                maxi = Math.max(maxi, value);
                            }
                        }
                    }

                    dp[i][j1][j2] = maxi;
                }
            }
        }

        // Robots start at (0,0) and (0,m-1)
        return dp[0][0][m - 1];
    }

    public static void main(String[] args) {

        int[][] matrix = {
                {2, 3, 1, 2},
                {3, 4, 2, 2},
                {5, 6, 3, 5}
        };

        System.out.println(maxChocolates(matrix));
    }
}
