
// ❌ Recursion → slow
// ✅ Memoization → fast
// 🏆 Tabulation → fastest & safest

// public class knapsack3 {

//     // Utility method to print DP array
//     public static void printDpArray(int dp[][]){
//         for(int i = 0; i < dp.length; i++){
//             for(int j = 0; j < dp[0].length; j++){
//                 System.out.print(dp[i][j] + " ");
//             }
//             System.out.println();
//         }
//         System.out.println();
//     }

//     // Tabulation method for 0-1 Knapsack Problem
//     static int knapSack(int W, int wt[], int val[]){
//         int n = val.length;

//         int dp[][] = new int[n + 1][W + 1];

//         // Base case: 0th column
//         for(int i = 0; i <= n; i++){
//             dp[i][0] = 0;
//         }

//         // Base case: 0th row
//         for(int j = 0; j <= W; j++){
//             dp[0][j] = 0;
//         }

//         // Fill DP table
//         for(int i = 1; i <= n; i++){
//             for(int j = 1; j <= W; j++){

//                 int v = val[i - 1];
//                 int w = wt[i - 1];

//                 if(w <= j){
//                     int include = v + dp[i - 1][j - w];
//                     int exclude = dp[i - 1][j];
//                     dp[i][j] = Math.max(include, exclude);
//                 } else {
//                     dp[i][j] = dp[i - 1][j];
//                 }
//             }
//         }

//         // Optional: print DP table
//         printDpArray(dp);

//         return dp[n][W];
//     }

//     public static void main(String[] args) {
//         int val[] = {15, 14, 10, 45, 30};
//         int wt[]  = {2, 5, 1, 3, 4};
//         int W = 7;

//         System.out.println("Maximum value in Knapsack = " + knapSack(W, wt, val));
//     }
// }




public class knapsack3 {
    // Tabulation method for 0-1 Knapsack Problem

     

    static int knapSack(int W, int wt[], int val[]){
        int n=val.length;
        int dp[][]=new int[n+1][W+1];
        for(int i=0;i<dp.length;i++){//0th column
            dp[i][0]=0;
        }
        for(int j=0;j<dp[0].length;j++){//0th row
            dp[0][j]=0;
        }

      

        // filling the dp array
        // i is for items
        // j is for weight
        for(int i=1;i<n+1;i++){//items
            for(int j=1;j<W+1;j++){//weight
                int v=val[i-1];//value of current item
                int w=wt[i-1];//weight of current item
                if(w<=j){//can include the item
                    int incProfit=v+dp[i-1][j-w];
                    int excProfit=dp[i-1][j];
                    dp[i][j]=Math.max(incProfit,excProfit);
                }else{
                    int excProfit=dp[i-1][j];
                    dp[i][j]=excProfit;
                }
            }
        }
        return dp[n][W];
    }
    public static void main(String[] args) {
        int val[] = { 15, 14, 10, 45, 30 };
        int wt[] = { 2, 5, 1, 3, 4 };
        int W = 7;

        System.out.println("Maximum value in Knapsack = " + knapSack(W, wt, val));

        
    }
}