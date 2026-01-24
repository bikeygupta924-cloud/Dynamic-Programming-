package Tuf;

import java.util.*;
// Question
// You are given a number of stairs. initially you are at 0 stairs,and you need to reach the nth
// stairs .Each time you can either climb by 1 stairs or 2 stairs.you are supposed to return the 
// number of distinct ways in which you can climb from the 0th step to nth step
public class Q2 {
// Approach:
// Recursion + Memoization (Top-Down Dynamic Programming)
    public static int ClimbingStairs(int n,int dp[]){
        if(n==0) return 1;
        if(n<0) return 0;
        if(dp[n]!=-1){
            return dp[n];
        }
        dp[n]=ClimbingStairs(n-1, dp)+ClimbingStairs(n-2, dp);
        return dp[n];

    }

// Tabulation Approach : Bottom up
    public static int ClimbingStairs1(int n,int dp1[]){
        dp1[0]=1;
        
        for(int i=1;i<=n;i++){
            if(i==1){
                dp1[i]=ClimbingStairs1(n-1,dp1);
            }
            else{
                 dp1[i]=ClimbingStairs1(i-1,dp1)+ClimbingStairs1(i-2, dp1);
            }
           
        }
        return dp1[n];
    }
    public static void main(String[] args) {
        int n=5;

        int dp[]=new int[n+1];
        Arrays.fill(dp,-1);
        System.out.println(ClimbingStairs(n, dp));

        int dp1[]=new int[n+1];

        System.out.println(ClimbingStairs1(n, dp1));

    }
}
