
// Given a 'N' * 'M' maze with obstacles, count and return the number of paths to reach 
// the right-bottom cell from the top-left cell. A cell in the given maze has a value -1 
// if it is a blockage or dead-end, else
// 0. From a given cell, we are allowed to move to cells (i+1, j) 
// and (i, j+1) only. Since the answer can be large, print it modulo 10^9 + 7.

// memoization 
// Time Complexity: O(M × N)
// Space Complexity: O(M × N) + O(M + N)

public class Q9 {
    public static int Findpath(int i,int j,int dp[][],int array[][]){
        // Base case
        if(i==0 && j==0) return 1;
        
        // out of bounds
        if(i<0 || j<0) return 0;

        // Obstacle
        if(array[i][j]==-1) return 0;

        // Already computed
        if(dp[i][j]!=-1){
            return dp[i][j];
        }

        int up=Findpath(i-1, j,dp,array);
        int left=Findpath(i, j-1,dp,array);

        dp[i][j]=up+left;
        return dp[i][j];
    }
    public static void main(String[] args) {
        int array[][]={
            {0,0,0},
            {0,-1,0},
            {0,0,0}
        };
        int m=array.length;
        int  n=array[0].length;

        int dp[][]=new int[m][n];

        // Initialize dp with -1
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                dp[i][j]=-1;
            }
        }
        System.out.println("The number of ways are : "+Findpath(m-1, n-1,dp,array));

    }
}
