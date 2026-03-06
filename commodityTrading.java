public class commodityTrading {

    public static int maxProfit(int maxTrades, int[] dailyPrices) {
        int n = dailyPrices.length;

        // Edge cases
        if (n == 0 || maxTrades == 0) {
            return 0;
        }

        // dp[t][i] = max profit using at most t trades up to day i
        int[][] dp = new int[maxTrades + 1][n];

        for (int t = 1; t <= maxTrades; t++) {
            int maxDiff = -dailyPrices[0];

            for (int i = 1; i < n; i++) {
                dp[t][i] = Math.max(
                        dp[t][i - 1],           // no trade on day i
                        dailyPrices[i] + maxDiff // sell on day i
                );

                maxDiff = Math.max(
                        maxDiff,
                        dp[t - 1][i] - dailyPrices[i]
                );
            }
        }

        return dp[maxTrades][n - 1];
    }

    // Example test
    public static void main(String[] args) {
        int maxTrades = 2;
        int[] dailyPrices = {2000, 4000, 1000};

        System.out.println(maxProfit(maxTrades, dailyPrices)); // Output: 2000
    }
}
