class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[][] dp = new int[n][amount + 1];

        for (int i = 0; i < n; i++) {
            dp[i][0] = 0;
        }

        for (int j = 1; j <= amount; j++) {
            if (j % coins[0] == 0) {
                dp[0][j] = j / coins[0];
            } else {
                dp[0][j] = amount + 1;
            }
        }

        for (int i = 1; i < n; i++) {
            int coin = coins[i];
            for (int j = 1; j <= amount; j++) {
                int exclude = dp[i - 1][j];
                int include = amount + 1;
                if (coin <= j && dp[i][j - coin] != amount + 1) {
                    include = 1 + dp[i][j - coin];
                }
                dp[i][j] = Math.min(exclude, include);
            }
        }

        return dp[n - 1][amount] >= amount + 1 ? -1 : dp[n - 1][amount];
    }
}