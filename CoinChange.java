// variation of unbounded knapsack
// Question - given an array of coins and a sum, 
// find the number of ways to make the sum using the coins

// Tabulation approach
// Time Complexity - O(n*sum)
// Space Complexity - O(n*sum)

// ❌ Recursion → slow
// ✅ Memoization → fast
// 🏆 Tabulation → fastest & safest




public class CoinChange {
    public static int coinChange(int conis[],int sum){
        int n=conis.length;
        int dp[][]=new int[n+1][sum+1];
        for(int i=0;i<n+1;i++){
            dp[i][0]=1;
        }
        for(int j=0;j<sum+1;j++){
            dp[0][j]=0;
        }
        for(int i=1;i<n+1;i++){
            for(int j=1;j<sum+1;j++){
                if(conis[i-1]<=j){// include
                    dp[i][j]=dp[i][j-conis[i-1]]+dp[i-1][j];
                }
                else{// not include
                    dp[i][j]=dp[i-1][j];
                }
            }
        }
        return dp[n][sum];
    }
    public static void main(String[] args) {
        int conis[]={1,2,3};
        int sum=4;

        System.out.println("The number of ways to make the sum is: "+coinChange(conis, sum));

    }
}
