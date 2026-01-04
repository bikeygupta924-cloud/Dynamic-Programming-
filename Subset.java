
// ❌ Recursion → slow
// ✅ Memoization → fast
// 🏆 Tabulation → fastest & safest


// Given an array of positive integers and a target sum,
// determine whether there exists a subset whose sum equals the target sum.
// For example, for the array {4, 2, 7, 1, 3} and target sum 10,

// This solution uses Dynamic Programming (Tabulation approach).
// Time Complexity: O(n * sum)
// Space Complexity: O(n * sum)

public class Subset {

    // Function to check if a subset with given sum exists
    public static boolean TargetSumSubset(int arr[], int sum) {

        int n = arr.length;

        // dp[i][j] = true
        // means using first i elements, we can form sum j
        boolean dp[][] = new boolean[n + 1][sum + 1];

        // Base Case:
        // If target sum is 0, subset is always possible (empty subset)
        for (int i = 0; i <= n; i++) {
            dp[i][0] = true;
        }

        // Fill DP table
        // i -> number of elements considered
        // j -> current target sum
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= sum; j++) {

                // Current element value
                int v = arr[i - 1];

                // Case 1: Include current element
                // Check if remaining sum (j - v) was possible earlier
                if (v <= j && dp[i - 1][j - v] == true) {
                    dp[i][j] = true;
                }

                // Case 2: Exclude current element
                // Check if sum j was already possible without this element
                else if (dp[i - 1][j] == true) {
                    dp[i][j] = true;
                }

                // Else dp[i][j] remains false
            }
        }

        // Print DP table for better understanding
        print(dp);

        // Final answer: can we form 'sum' using all elements?
        return dp[n][sum];
    }

    // Utility method to print the DP table
    public static void print(boolean dp[][]) {
        for (int i = 0; i < dp.length; i++) {
            for (int j = 0; j < dp[0].length; j++) {
                System.out.print(dp[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        // Input array
        int arr[] = {4, 2, 7, 1, 3};

        // Target sum
        int sum = 10;

        // Output: true
        // Subset example: {4, 2, 1, 3} → sum = 10
        System.out.println(TargetSumSubset(arr, sum));
    }
}
