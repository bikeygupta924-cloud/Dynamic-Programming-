public class Knapsack01 {

// ❌ Recursion → slow
// ✅ Memoization → fast
// 🏆 Tabulation → fastest & safest

    /*
     * Recursive function to solve the 0-1 Knapsack problem
     *
     * val[] → array of values of items
     * wt[]  → array of weights of items
     * w     → remaining capacity of the knapsack
     * n     → number of items available
     *
     * Time Complexity: O(2^n)
     *   - For each item, we have two choices: include or exclude
     *
     * Space Complexity: O(n)
     *   - Due to recursion stack (maximum depth = n)
     */
    public static int knapsack(int val[], int wt[], int w, int n) {

        // 🛑 Base Case:
        // If no items left OR knapsack capacity becomes 0
        // then no profit can be made
        if (w == 0 || n == 0) {
            return 0;
        }

        // ✅ Case 1: Weight of the current item is less than or equal to capacity
        if (wt[n - 1] <= w) {

            // ✔ Include the current item
            // Value of current item + profit from remaining capacity
            int include = val[n - 1] +
                    knapsack(val, wt, w - wt[n - 1], n - 1);

            // ❌ Exclude the current item
            // Move to the next item without reducing capacity
            int exclude = knapsack(val, wt, w, n - 1);

            // Return the maximum profit of include or exclude
            return Math.max(include, exclude);
        }
        else {
            // ❌ Case 2: Weight of the current item is more than capacity
            // Cannot include the item, so skip it
            return knapsack(val, wt, w, n - 1);
        }
    }

    public static void main(String[] args) {

        // Values of items
        int val[] = {15, 14, 10, 45, 30};

        // Weights of items
        int wt[] = {2, 5, 1, 3, 4};

        // Maximum capacity of the knapsack
        int W = 7;

        // Number of items
        int n = val.length;

        // Function call to find maximum profit
        int maxProfit = knapsack(val, wt, W, n);

        // Output result
        System.out.println("Maximum profit is: " + maxProfit);
    }
}