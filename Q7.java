
// Ninja is planing this 'N' days-long training schedule.
//  Each day, he can perform any one of these three activities. (Running, Fighting Practice or Learning New Moves). 
// Each activity has some merit points on each day. 
// As Ninja has to improve all his skills, he can't do the same activity in two consecutive days.
//  Can you help Ninja find out the maximum merit points Ninja can earn?
// You are given a 2D array of size N*3 'POINTS' (its means 3 columns and n rows)
// with the points corresponding to each day and activity.
//  Your task is to calculate the maximum number of merit points that Ninja can earn. in java

// (Memoization)

import java.util.*;

public class Q7 {

    /*
     * solve(day, last, points, dp)
     *
     * day   → current day index (0-based)
     * last  → activity done on the previous day
     *         0 = Running
     *         1 = Fighting Practice
     *         2 = Learning New Moves
     *         3 = No activity (used only for the first call)
     * points → merit points matrix
     * dp     → memoization table
     */
    public static int solve(int day, int last, int[][] points, int[][] dp) {

        // 🔹 Base Case: If it's the first day (day 0)
        if (day == 0) {
            int max = 0;

            // Try all activities except the last one
            for (int task = 0; task < 3; task++) {
                if (task != last) {
                    max = Math.max(max, points[0][task]);
                }
            }
            return max;
        }

        // 🔹 If result already computed, return it
        if (dp[day][last] != -1) {
            return dp[day][last];
        }

        int max = 0;

        // 🔹 Try all 3 activities for the current day
        for (int task = 0; task < 3; task++) {

            // Ensure the same activity is not repeated
            if (task != last) {

                // Current day's points + best of previous days
                int merit = points[day][task]
                            + solve(day - 1, task, points, dp);

                max = Math.max(max, merit);
            }
        }

        // 🔹 Store result in dp table and return
        return dp[day][last] = max;
    }

    /*
     * ninjaTraining(n, points)
     *
     * n      → number of days
     * points → merit points for each activity per day
     */
    public static int ninjaTraining(int n, int[][] points) {

        // DP table: dp[day][last]
        // last ranges from 0 to 3 (3 = no previous activity)
        int[][] dp = new int[n][4];

        // Initialize dp table with -1
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        // Start from the last day with no previous activity
        return solve(n - 1, 3, points, dp);
    }

    // 🔹 Driver Code
    public static void main(String[] args) {

        int[][] points = {
            {10, 40, 70},
            {20, 50, 80},
            {30, 60, 90}
        };

        // Output: 210
        System.out.println(ninjaTraining(points.length, points));
    }
}
 