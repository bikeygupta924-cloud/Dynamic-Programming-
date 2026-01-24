
// memoization table
// Time Complexity: O(N*M*M)
// Space Complexity: O(N*M*M) + O(N*M)

// Ninja has a 'GRID' of size 'R' X 'C'. Each cell of the grid contains some chocolates.
//  Ninja has two friends Alice and Bob, and he wants to collect as many chocolates as possible 
// with the help of his friends. Initially, Alice is in the top-left position i.e. (0, 0), 
// and Bob is in the top-right place i.e. (0, 'C' - 1) Ih the grid. 
// Each of them can move from their current cell to the cells just below them. 
// When anyone passes from any cell, he will pick all chocolates in it, 
// and then the number of chocolates in that cell will become zero. If both stay in 
// the same cell, only one of them will pick the chocolates in it.
// If Alice or Bob is at (i, j) then they can move to (i + 1, j). (i + 1, j - 1) 
// or (i + 1, j + 1). They will always stay inside the 'GRID'.
// Your task is to find the maximum number of chocolates Ninja can collect with 
// the help of his friends by following the above rules.


public class Q13 {

    /*
     * Findmax():
     * i  -> current row
     * j1 -> column of Robot 1
     * j2 -> column of Robot 2
     * n  -> total rows
     * m  -> total columns
     * dp -> memoization table (row, col1, col2)
     */
    public static int Findmax(int i, int j1, int j2,
                              int n, int m,
                              int[][] matrix,
                              int[][][] dp) {

        // ❌ Out of boundary check for both robots
        // If any robot goes outside the grid, discard this path
        if (j1 < 0 || j1 >= m || j2 < 0 || j2 >= m)
            return (int) -1e9;

        // ✅ Base case:
        // If both robots reach the last row
        if (i == n - 1) {
            // If both robots are on the same cell,
            // count the value only once
            if (j1 == j2)
                return matrix[i][j1];
            else
                // Otherwise, collect chocolates from both cells
                return matrix[i][j1] + matrix[i][j2];
        }

        // ✅ Memoization check
        // If this state is already computed, return it
        if (dp[i][j1][j2] != -1)
            return dp[i][j1][j2];

        // Initialize maximum chocolates for this state
        int maxi = (int) -1e9;

        // 🔁 Try all 3 possible moves for both robots
        // di -> movement of robot 1 (-1, 0, +1)
        // dj -> movement of robot 2 (-1, 0, +1)
        for (int di = -1; di <= 1; di++) {
            for (int dj = -1; dj <= 1; dj++) {

                int value;

                // If both robots are on the same cell,
                // count the chocolate once
                if (j1 == j2)
                    value = matrix[i][j1];
                else
                    value = matrix[i][j1] + matrix[i][j2];

                // Move both robots to the next row
                value += Findmax(i + 1,
                                 j1 + di,
                                 j2 + dj,
                                 n, m, matrix, dp);

                // Take maximum of all possible paths
                maxi = Math.max(maxi, value);
            }
        }

        // Store result in dp table and return
        return dp[i][j1][j2] = maxi;
    }

    public static void main(String[] args) {

        // Input grid
        int[][] matrix = {
                {2, 3, 1, 2},
                {3, 4, 2, 2},
                {5, 6, 3, 5}
        };

        int n = matrix.length;      // number of rows
        int m = matrix[0].length;   // number of columns

        // 3D DP array:
        // dp[row][robot1_col][robot2_col]
        int[][][] dp = new int[n][m][m];

        // Initialize dp with -1
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                for (int k = 0; k < m; k++)
                    dp[i][j][k] = -1;

        // Robots start at:
        // Robot 1 -> (0, 0)
        // Robot 2 -> (0, m-1)
        System.out.println(Findmax(0, 0, m - 1, n, m, matrix, dp));
    }
}
