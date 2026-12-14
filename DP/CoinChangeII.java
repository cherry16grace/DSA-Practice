class Solution {
    public int count(int[] coins, int N, int amount) {

        int mod = 1000000007;
        int[] dp = new int[amount + 1];

        dp[0] = 1;

        for (int coin : coins) {
            for (int j = coin; j <= amount; j++) {
                dp[j] = (int)((dp[j] + (long)dp[j - coin]) % mod);
            }
        }

        return dp[amount];
    }
}