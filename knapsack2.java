public class knapsack2 {
    // ❌ Recursion → slow
    // ✅ Memoization → fast
    // 🏆 Tabulation → fastest & safest

    /*
     * Memoization approach to solve 0-1 Knapsack Problem
     *
     * Time Complexity:  O(n * W)
     * Space Complexity: O(n * W) for DP table
     *                   + O(n) for recursion stack
     */

    public static int Knapsack2(int val[], int wt[], int W, int n, int dp[][]) {

        // Base Case:
        // If no items left OR knapsack capacity becomes 0
        if (n == 0 || W == 0) {
            return 0;
        }

        // If result for this state is already calculated, return it
        if (dp[n][W] != -1) {
            return dp[n][W];
        }

        // If weight of current item is less than or equal to capacity
        if (wt[n - 1] <= W) {

            // Option 1: Include the current item
            int include = val[n - 1] 
                         + Knapsack2(val, wt, W - wt[n - 1], n - 1, dp);

            // Option 2: Exclude the current item
            int exclude = Knapsack2(val, wt, W, n - 1, dp);

            // Store the maximum of include and exclude
            dp[n][W] = Math.max(include, exclude);
            return dp[n][W];
        }
        else {
            // If current item cannot be included due to weight constraint
            dp[n][W] = Knapsack2(val, wt, W, n - 1, dp);
            return dp[n][W];
        }
    }

    public static void main(String[] args) {

        // Values of items
        int val[] = {15, 14, 10, 45, 30};

        // Weights of items
        int wt[] = {2, 5, 1, 3, 4};

        // Capacity of knapsack
        int W = 7;

        // Number of items
        int n = val.length;

        // DP table initialized with -1
        int dp[][] = new int[n + 1][W + 1];
        for (int i = 0; i < dp.length; i++) {
            for (int j = 0; j < dp[0].length; j++) {
                dp[i][j] = -1;
            }
        }

        // Call Knapsack function
        int maxProfit = Knapsack2(val, wt, W, n, dp);

        // Output result
        System.out.println("Maximum profit is: " + maxProfit);
    }
}
