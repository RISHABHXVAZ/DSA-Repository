class Solution {
    int func(int i, int amt, int[] coins, int[][] dp) {
        if (amt == 0)
            return 0;
        if (i == coins.length)
            return Integer.MAX_VALUE;
        if (dp[i][amt] != -1)
            return dp[i][amt];
        int take = Integer.MAX_VALUE;
        if (coins[i] <= amt) {
            int step = func(i, amt - coins[i], coins, dp);
            if (step != Integer.MAX_VALUE) {
                take = 1 + step;
            }
        }
        int skip = func(i + 1, amt, coins, dp);

        return dp[i][amt] = (int) Math.min(take, skip);
    }

    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[][] dp = new int[n+1][amount + 1];
        // for(int i = 0; i < n; i++){
        //     Arrays.fill(dp[i], -1);
        // }
        // int ans = func(0, amount, coins, dp);
        // return ans == Integer.MAX_VALUE ? -1 : ans;
        Arrays.fill(dp[n], Integer.MAX_VALUE);
        for(int i = 0; i <= n; i++) dp[i][0] = 0;
        for (int i = n - 1; i >= 0; i--) {
            for (int amt = 0; amt <= amount; amt++) {
                int take = Integer.MAX_VALUE;
                if (coins[i] <= amt) {
                    int step = dp[i][amt-coins[i]];
                    if (step != Integer.MAX_VALUE) {
                        take = 1 + step;
                    }
                }
                int skip = dp[i+1][amt];
                dp[i][amt] = (int)Math.min(take, skip);
            }
        }

        return dp[0][amount] == Integer.MAX_VALUE ? -1 : dp[0][amount];
    }
}