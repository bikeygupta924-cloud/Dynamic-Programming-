// ❌ Recursion → slow
// ✅ Memoization → fast
// 🏆 Tabulation → fastest & safest



// variation of unbounded knapsack
// Tabulation approach
// Time Complexity - O(n*rodLength)
// Space Complexity - O(n*rodLength)

// Given a rod of length n inches and an array of prices that includes prices of all pieces of size smaller than n.
// Determine the maximum value obtainable by cutting up the rod and selling the pieces
// length 1 2 3 4 5 6 7 8
// price 1 5 8 9 10 17 17 20


// if there is no length or rodLength  or item is 0 then max price is 0
// if there is no bag capacity or weight is 0 then max price is 0


public class RodCutting {
    public static int rodCutting(int length[],int price[],int rodLength){
        int n=length.length;
        int dp[][]=new int[n+1][rodLength+1];
        for(int i=0;i<n+1;i++){
            for(int j=0;j<rodLength+1;j++){
                if(i==0 || j==0){
                    dp[i][j]=0;
                }
        }
    }

    for(int i=1;i<n+1;i++){
        for(int j=1;j<rodLength+1;j++){
            if(length[i-1]<=j){
                dp[i][j]=Math.max(price[i-1]+dp[i][j-length[i-1]],dp[i-1][j]);
            }
            else{
                dp[i][j]=dp[i-1][j];
            }
        }
    }
    return dp[n][rodLength];
    }
    public static void main(String[] args) {
        int length[]={1,2,3,4,5,6,7,8};
        int price[]={1,5,8,9,10,17,17,20};
        int rodLength=8;

        System.out.println("The maximum obtainable value is: "+rodCutting(length, price, rodLength));
    }
}
