
// ❌ Recursion → slow
// ✅ Memoization → fast
// 🏆 Tabulation → fastest & safest


// Question: Given a set of items, each with a weight and a value,
// determine the maximum value that can be obtained with a knapsack
// of a given capacity W, where each item can be chosen multiple times.
// example: val[] = {15, 14, 10, 45, 30}, wt[] = {2, 5, 1, 3, 4}, W = 7


// Tabulation approach for Unbounded Knapsack Problem
// Time Complexity: O(n * W)
// Space Complexity: O(n * W)

public class Unbounded_knapsack {
    public static int Unbounded(int val[],int wt[],int W){
        int n=val.length;
        int dp[][]=new int[n+1][W+1];
        for(int i=0;i<n+1;i++){
            dp[i][0]=0;
        }
        for(int j=0;j<W+1;j++){
            dp[0][j]=0;
        }

        for(int i=1;i<n+1;i++){//items
            for(int j=1;j<W+1;j++){//weight
                if(wt[i-1]<=j){//can include
                    dp[i][j]=Math.max(val[i-1]+dp[i][j-wt[i-1]],dp[i-1][j]);
                }
                else{//cannot include
                    dp[i][j]=dp[i-1][j];
                }
            }
        }
        return dp[n][W];
    }
    public static void main(String[] args) {
        System.out.println("Unbounded Knapsack Problem");
        int val[] = {15, 14, 10, 45, 30};
        int wt[] = {2, 5, 1, 3, 4};
        int W = 7;
        System.out.println(Unbounded(val,wt,W));
    }
}
