
// ❌ Recursion → slow
// ✅ Memoization → fast
// 🏆 Tabulation → fastest & safest

// Tabulation Approach
// Time Complexity: O(n*m)
// Space Complexity: O(n*m)

// Edit Distance
// Given two strings word1 and word2, return the minimum number of operations required to convert wordi to word2.
// You have the following three operations permitted on a word:
// • Insert a character
// • Delete a character
// • Replace a character

// word1 = "intention", word2 = "execution"

// intention -> inention (remove 't')
// inention - enention (replace 'i' with 'e') 
// enention -> exention (replace 'n' with 'x')
// exention -> exection (replace "n' with 'c') 
// exection -> execution (insert 'u')

// ans = 5

public class EditDistance {
    public static int editdistance(String str1,String str2){
        int n=str1.length();
        int m=str2.length();
        int dp[][]=new int[n+1][m+1];

        // Initialization
        for(int i=0;i<n+1;i++){
            for(int j=0;j<m+1;j++){
                if(i==0){// if row is 0 then we have to add all the characters of the column
                    dp[i][j]=j;
                }
                if(j==0){// if column is 0 then we have to add all the characters of the row
                    dp[i][j]=i;
                }
            }
        }

        // Bottom Up
        for(int i=1;i<n+1;i++){
            for(int j=1;j<m+1;j++){
                if(str1.charAt(i-1)==str2.charAt(j-1)){//same
                    dp[i][j]=dp[i-1][j-1];
                }
                else{// difference
                    int add=dp[i][j-1]+1;
                    int remove=dp[i-1][j]+1;
                    int replace=dp[i-1][j-1]+1;
                    dp[i][j]=Math.min(add,Math.min(remove,replace));
                }
            }
        }
            return dp[n][m];
    }
    public static void main(String[] args) {
        String str1="intention";
        String str2="Execution";

        System.out.println(" The minimum number of operations required to convert word1 to word2 is "+editdistance(str1, str2)+" .");
    }
}
