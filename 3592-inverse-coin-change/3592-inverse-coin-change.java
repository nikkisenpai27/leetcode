import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> findCoins(int[] numWays) {
        int n = numWays.length;
        int[] dp = new int[n + 1];
        List<Integer> coins = new ArrayList<>();
        dp[0] = 1; // One way to make amount 0
        
        for (int i = 0; i < n; i++) {
            int amount = i + 1;
            int ways = numWays[i];
            
            // If the current DP count is one less than the target, a new coin is needed
            if (ways > 0 && dp[amount] == ways - 1) {
                coins.add(amount);
                // Update DP with the new coin (unbounded knapsack)
                for (int coin = amount; coin <= n; coin++) {
                    dp[coin] += dp[coin - amount];
                }
            }
            
            // If after adding the coin (or not), the count doesn't match, no solution exists
            if (dp[amount] != ways) {
                return new ArrayList<>();
            }
        }
        
        return coins;
    }
}