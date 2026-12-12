class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 100);
        dp[0] = 0;
        for(int a = 1; a <= amount; a++){
            for(int coin : coins){
                if(a >= coin){
                    dp[a] = Math.min(dp[a], dp[a - coin] + 1);
                }
            }
        }
        return dp[amount] == amount + 100 ? -1 : dp[amount];
    }
}
