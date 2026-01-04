import java.util.*;

public class CatalansNumber {

// ❌ Recursion → slow
// ✅ Memoization → fast
// 🏆 Tabulation → fastest & safest

    /*
     * ------------------------------------------------------------
     * CATALAN NUMBER
     * Cn = Σ (Ci * Cn-i-1)   for i = 0 to n-1
     *
     * Used in problems like:
     * - Number of BSTs with n nodes
     * - Valid Parentheses
     * - Mountain Ranges
     * - Triangulation of polygons
     * ------------------------------------------------------------
     */

    /*
     * APPROACH 1: RECURSION
     * ------------------------------------------------------------
     * Idea:
     * - Use the direct recursive formula of Catalan numbers
     * - Break the problem into smaller subproblems
     *
     * Time Complexity:
     * - Exponential → O(2^n) (due to repeated subproblems)
     *
     * Space Complexity:
     * - O(n) (recursion stack depth)
     */
    public static int catalan(int n){
        // Base case
        if(n == 0 || n == 1){
            return 1;
        }

        int ans = 0;

        // Recursive computation
        for(int i = 0; i <= n - 1; i++){
            ans += catalan(i) * catalan(n - i - 1);
        }

        return ans;
    }

    /*
     * APPROACH 2: MEMOIZATION (Top-Down DP)
     * ------------------------------------------------------------
     * Idea:
     * - Store results of subproblems in dp[] array
     * - Avoid recalculating already solved states
     *
     * Time Complexity:
     * - O(n^2)
     *
     * Space Complexity:
     * - O(n) for dp array
     * - O(n) for recursion stack
     */
    public static int catalanmemo(int n, int dp[]){
        // Base case
        if(n == 0 || n == 1){
            return 1;
        }

        // If already computed, return stored value
        if(dp[n] != -1){
            return dp[n];
        }

        int ans = 0;

        // Solve using memoization
        for(int i = 0; i < n; i++){
            ans += catalanmemo(i, dp) * catalanmemo(n - i - 1, dp);
        }

        // Store result
        dp[n] = ans;
        return ans;
    }

    /*
     * APPROACH 3: TABULATION (Bottom-Up DP)
     * ------------------------------------------------------------
     * Idea:
     * - Build solution iteratively from 0 to n
     * - dp[i] stores the ith Catalan number
     *
     * Time Complexity:
     * - O(n^2)
     *
     * Space Complexity:
     * - O(n)
     */
    public static int catalantab(int n){
        int dp[] = new int[n + 1];

        // Base cases
        dp[0] = 1;
        dp[1] = 1;

        // Fill dp array iteratively
        for(int i = 2; i <= n; i++){
            for(int j = 0; j < i; j++){
                dp[i] += dp[j] * dp[i - j - 1];
            }
        }

        return dp[n];
    }

    public static void main(String[] args) {
        int n = 4;

        // Recursion
        System.out.println("Catalan Number (Recursion): " + catalan(n));

        // Memoization
        int dp[] = new int[n + 1];
        Arrays.fill(dp, -1);
        System.out.println("Catalan Number (Memoization): " + catalanmemo(n, dp));

        // Tabulation
        System.out.println("Catalan Number (Tabulation): " + catalantab(n));
    }
}
