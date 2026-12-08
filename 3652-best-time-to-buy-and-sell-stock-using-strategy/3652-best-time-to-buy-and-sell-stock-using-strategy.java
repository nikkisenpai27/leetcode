class Solution {
    public long maxProfit(int[] prices, int[] strategy, int k) {
        int n = prices.length;
        int half = k / 2;
        
        // 1. Calculate the initial profit without any modification
        long baseProfit = 0;
        for (int i = 0; i < n; i++) {
            baseProfit += (long) strategy[i] * prices[i];
        }
        
        // 2. Initialize the first window [0, k - 1]
        long oldWindowProfit = 0;
        for (int i = 0; i < k; i++) {
            oldWindowProfit += (long) strategy[i] * prices[i];
        }
        
        // Second half of the first window [half, k - 1] becomes 1 (sell)
        long newWindowProfit = 0;
        for (int i = half; i < k; i++) {
            newWindowProfit += prices[i];
        }
        
        // At most one modification is allowed, so we can always choose 0 change (no modification)
        long maxDelta = Math.max(0L, newWindowProfit - oldWindowProfit);
        
        // 3. Slide the window from index 1 to n - k
        for (int i = 1; i <= n - k; i++) {
            // Update oldWindowProfit: remove (i - 1), add (i + k - 1)
            oldWindowProfit -= (long) strategy[i - 1] * prices[i - 1];
            oldWindowProfit += (long) strategy[i + k - 1] * prices[i + k - 1];
            
            // Update newWindowProfit (covers [i + half, i + k - 1]):
            // remove (i + half - 1), add (i + k - 1)
            newWindowProfit -= prices[i + half - 1];
            newWindowProfit += prices[i + k - 1];
            
            maxDelta = Math.max(maxDelta, newWindowProfit - oldWindowProfit);
        }
        
        return baseProfit + maxDelta;
    }
}