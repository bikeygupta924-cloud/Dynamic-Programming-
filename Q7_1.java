
// Tabulation

public class Q7_1 {

    /*
     * ninjaTraining(n, points)
     *
     * n      → total number of days
     * points → merit points for each activity on each day
     *
     * dp[day][activity] represents:
     * Maximum merit points earned till 'day'
     * if Ninja performs 'activity' on that day.
     *
     * activity:
     * 0 → Running
     * 1 → Fighting Practice
     * 2 → Learning New Moves
     */
    public static int ninjaTraining(int n, int[][] points) {

        // DP table of size n x 3
        int[][] dp = new int[n][3];

        // 🔹 Base Case: Day 0
        // If Ninja chooses an activity on day 0,
        // he simply earns the points of that activity
        dp[0][0] = points[0][0]; // Running
        dp[0][1] = points[0][1]; // Fighting
        dp[0][2] = points[0][2]; // Learning

        // 🔹 Fill DP table for remaining days
        for (int day = 1; day < n; day++) {

            // Try each activity for the current day
            for (int curr = 0; curr < 3; curr++) {

                dp[day][curr] = 0;

                // Compare with all activities of previous day
                for (int prev = 0; prev < 3; prev++) {

                    // Ensure Ninja does not repeat the same activity
                    if (prev != curr) {

                        dp[day][curr] = Math.max(
                            dp[day][curr],
                            points[day][curr] + dp[day - 1][prev]
                        );
                    }
                }
            }
        }

        // 🔹 Final Answer:
        // Maximum points on the last day
        return Math.max(
                dp[n - 1][0],
                Math.max(dp[n - 1][1], dp[n - 1][2])
        );
    }

    // 🔹 Driver Code
    public static void main(String[] args) {

        int[][] points = {
            {10, 40, 70},
            {20, 50, 80},
            {30, 60, 90}
        };

        int n = points.length;

        // Output: 210
        System.out.println(ninjaTraining(n, points));
    }
}
