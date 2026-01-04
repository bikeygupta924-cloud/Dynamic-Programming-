
// ❌ Recursion → slow
// ✅ Memoization → fast
// 🏆 Tabulation → fastest & safest




// ----------------------Hard Problem------------------------------
// Wildcard Matching (Dynamic Programming) tabulation approach
// ----------------------------------------------------
// TIME COMPLEXITY:
// O(n × m)
// where n = length of text, m = length of pattern
//SPACE COMPLEXITY:
// O(n × m) for the DP table
// ----------------------------------------------------
// Given a text and a wildcard pattern, check whether the pattern
// matches the entire text.
//
// Wildcard rules:
// '?'  -> matches exactly one character
// '*'  -> matches any sequence of characters (including empty)
//
// Example:
// Text    = "baaabab"
// Pattern = "*****ba*****ab"  -> true
// Pattern = "a*ab"            -> false
// ----------------------------------------------------

public class Wildcard_matching {

    // Function to check if string s matches pattern p
    public static boolean isMatch(String s, String p) {

        int n = s.length();   // length of text
        int m = p.length();   // length of pattern

        // dp[i][j] = true if first i characters of s
        // match first j characters of p
        boolean dp[][] = new boolean[n + 1][m + 1];

        // Base case:
        // Empty string matches empty pattern
        dp[0][0] = true;

        // If pattern is empty but string is not,
        // matching is not possible
        for (int i = 1; i <= n; i++) {
            dp[i][0] = false;
        }

        // If string is empty, pattern can match only if
        // all characters in pattern are '*'
        for (int j = 1; j <= m; j++) {
            if (p.charAt(j - 1) == '*') {
                dp[0][j] = dp[0][j - 1];
            }
        }

        // Fill the DP table using bottom-up approach
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {

                // Case 1:
                // Characters match or pattern has '?'
                if (s.charAt(i - 1) == p.charAt(j - 1) ||
                    p.charAt(j - 1) == '?') {

                    dp[i][j] = dp[i - 1][j - 1];
                }

                // Case 2:
                // Pattern has '*'
                // '*' can:
                // 1) Match empty sequence  -> dp[i][j - 1]
                // 2) Match one/more chars  -> dp[i - 1][j]
                else if (p.charAt(j - 1) == '*') {

                    dp[i][j] = dp[i - 1][j] || dp[i][j - 1];
                }

                // Case 3:
                // Characters do not match
                else {
                    dp[i][j] = false;
                }
            }
        }

        // Final answer:
        // Whether entire string matches entire pattern
        return dp[n][m];
    }

    public static void main(String[] args) {

        String s = "baaabab";
        String p = "*****ba*****ab";

        // Output: true
        System.out.println(isMatch(s, p));
    }
}
