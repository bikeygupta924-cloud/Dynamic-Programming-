
// ❌ Recursion → slow
// ✅ Memoization → fast
// 🏆 Tabulation → fastest & safest

// Longest Common Subsequence

// Tabulation approach

// Time Complexity - O(n*m)
// Space Complexity - O(n*m)

public class LCS3 {
    public static int lcs(String str1,String str2,int n,int m){
        int dp[][]=new int[n+1][m+1];

        // Initialization works like base case 
        for(int i=0;i<n+1;i++){
            for(int j=0;j<m+1;j++){
                if(i==0 || j==0){
                    dp[i][j]=0;
                }
            }
        } 
        for(int i=1;i<n+1;i++){
            for(int j=1;j<m+1;j++){
                if(str1.charAt(i-1)==str2.charAt(j-1)){
                    dp[i][j]=dp[i-1][j-1]+1;
                }
                else{
                    int ans1=dp[i-1][j];
                    int ans2=dp[i][j-1];
                    dp[i][j]=Math.max(ans1, ans2);
                }
            }
        }
        return dp[n][m];
    }
    public static void main(String[] args) {
        String str1="abcdge";
        String str2="abedg";

        System.out.println("The length of Longest Common Subsequence is: "+lcs(str1, str2, str1.length(), str2.length()));
    }
}
