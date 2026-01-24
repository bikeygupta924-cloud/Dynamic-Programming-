// Grid Unique Paths : DP on Grids (DP8)

//Question

// Problem Statement: Given two integers m and n, representing 
// the number of rows and columns of a 2d array named matrix. 
// Return the number of unique ways to go from the top-left cell (matrix[0][0])
//  to the bottom-right cell (matrix[m-1][n-1]).

// You are present at point 'A' which is the top-left cell of an M X N matrix, your destination is point
// 'B', which is the bottom-right cell of the same matrix. 
// Your task is to find the total number of unique paths from point 'A' to point 'B'.
// In other words, you will be given the dimensions of the matrix as integers 'M' and 'N',
//  your task is to find the total number of unique paths from the cell
// MATRIX[0][0] to MATRIX['M' - 1]['N' - 1].

// To traverse in the matrix, you can either move Right or Down at each step. 
// For example in a given point MATRIX[i] [il, you can move to either MATRIX[i + 1][j] or MATRIX[i][j + 1].


public class Q8 {

// memoization 
// Time Complexity: O(M*N)
// Space Complexity: O((M-1)+(N-1)) + O(M*N)

    public static int Findpath(int i,int j,int m,int n,int dp[][]){
        if(i==0 && j==0) return 1;
        if(i<0 || j<0) return 0;

        if(dp[i][j]!=-1){
            return dp[i][j];
        }

        int up=Findpath(i-1,j,m,n,dp);
        int left=Findpath(i,j-1,m,n,dp);
        return dp[i][j]=up+left;
    }

// tabulation
// Time Complexity: O(M*N)
// Space Complexity: O(M*N)

    public static int Findpath1(int m, int n) {
    int dp[][] = new int[m][n];

    for (int i = 0; i < m; i++) {
        for (int j = 0; j < n; j++) {

            if (i == 0 && j == 0) {
                dp[i][j] = 1;
                continue; // 🔑 important
            }

            int up = 0;
            int left = 0;

            if (i > 0) up = dp[i - 1][j];
            if (j > 0) left = dp[i][j - 1];

            dp[i][j] = up + left;
        }
    }
    return dp[m - 1][n - 1];
}


    public static void main(String[] args) {
        int m=3;
        int n=2;

// memoization
        int dp[][]=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                dp[i][j]=-1;
            }
        }
        System.out.println(" The number of ways are :"+Findpath(m-1,n-1,m,n,dp));

// tabulation
        System.out.println(" The number of ways are :"+Findpath1(m,n));
    }
}
