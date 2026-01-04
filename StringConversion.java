
// ❌ Recursion → slow
// ✅ Memoization → fast
// 🏆 Tabulation → fastest & safest

// Tabulation approach
// Time Complexity - O(n*m)
// Space Complexity - O(n*m)

// String Conversion 
// Convert Stringl to String2 with only insertion & deletion.
// Print number of deletions & insertions.
// stri = "pear" str2 ="sea"


public class StringConversion {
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
                    dp[i][j]=Math.min(add,remove);
                }
            }
        }
            return dp[n][m];
     }
    public static void main(String[] args) {
        String str1="pear";
        String str2="sea";

        System.out.println(" The minimum number of operations required to convert word1 to word2 is "+editdistance(str1, str2)+" .");
        
    }
}
