
// Mr. X is a professional robber planning to rob houses along a street.
// Each house has a certain amount of money hidden. All houses along this street are arranged in a circle. 
// That means the first house is the neighbor of the last one. Meanwhile, adjacent houses have a security system connected,
//  and it will automatically contact the police if two adjacent houses were broken into on the same night.
// You are given an array/list of non-negative integers 'ARR' representing the amount of money of each house.
//  Your task is to return the maximum amount of money Mr. X can rob tonight without alerting the police.

// wrong solution

package Tuf;
import java.util.*;
public class Q6 {
    public static int RobHouses(int idx,int money[],int dp[]){
        if(idx==0) return money[0];
        if(idx<0) return 0;
        if(dp[idx]!=-1){
            return dp[idx];
        }

        int pick = money[idx] + RobHouses(idx - 2, money, dp);
    int notPick = RobHouses(idx - 1, money, dp);

        return dp[idx]=Math.max(pick, notPick);
    }
    public static void main(String[] args) {
        int money[] = {1, 5, 1, 2, 6};
        int n=money.length;
        int dp[]=new int[n];
        Arrays.fill(dp,-1);
        System.out.println(RobHouses(n-1, money, dp));
    }
}
