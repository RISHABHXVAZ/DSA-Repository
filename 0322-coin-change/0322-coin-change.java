class Solution {
    int func(int i, int amt, int[] coins, int[][] dp){
        if(amt == 0) return 0;
        if(i == coins.length) return Integer.MAX_VALUE;
        if(dp[i][amt] != -1) return dp[i][amt];
        int take = Integer.MAX_VALUE;
        if(coins[i] <= amt){
            int step = func(i, amt-coins[i], coins, dp);
            if(step != Integer.MAX_VALUE){
                take = 1 + step;
            }
        }
        int skip = func(i+1, amt, coins, dp);

        return dp[i][amt] = (int)Math.min(take, skip);
    }
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[][] dp = new int[n][amount+1];
        for(int i = 0; i < n; i++){
            Arrays.fill(dp[i], -1);
        }
        int ans = func(0, amount, coins, dp);
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}