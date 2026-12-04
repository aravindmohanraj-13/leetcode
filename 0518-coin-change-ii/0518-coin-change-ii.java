class Solution {
    public int change(int amount, int[] coins) {
        int n = coins.length;
        int [][] dp = new int[n][amount + 1];
        for(int i = 0 ; i < n ; i++){
            dp[i][0] = 1;
        }

        for(int j = 1 ; j <= amount ; j++){
            if(j % coins[0] == 0){
                dp[0][j] = 1;
            }else{
                dp[0][j] = 0;
            }
        }

        for(int i = 1 ; i < n ; i++){
            int coin = coins[i];
            for(int j = 1 ; j <= amount ; j++){
                int exclude = dp[i -1][j];
                int include = 0;

                if(coin <= j){
                    include = dp[i][j - coin];
                }
                dp[i][j] = exclude + include;
            }
        }
        return dp[n - 1][amount];
    }
}