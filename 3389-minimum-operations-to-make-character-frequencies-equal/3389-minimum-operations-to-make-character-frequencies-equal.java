class Solution {
    public int makeStringGood(String s) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        
        int maxFreq = 0;
        for (int f : freq) {
            if (f > maxFreq) maxFreq = f;
        }
        
        int ans = Integer.MAX_VALUE;
        // Enumerate target frequency
        for (int target = 1; target <= maxFreq; target++) {
            // dp[i][0]: minimum cost when the i-th character is cleared
            // dp[i][1]: minimum cost when the i-th character is adjusted to target
            int[][] dp = new int[26][2];
            
            // Initialize the first character
            dp[0][0] = freq[0]; // Clear: delete all
            dp[0][1] = Math.abs(freq[0] - target); // Adjust to target: insert or delete
            
            for (int i = 1; i < 26; i++) {
                int diff = freq[i] - target;
                int absDiff = Math.abs(diff);
                
                // Case 1: Current character cleared
                dp[i][0] = Math.min(dp[i-1][0], dp[i-1][1]) + freq[i];
                
                // Case 2: Current character adjusted to target (without using "change letter" optimization)
                dp[i][1] = Math.min(dp[i-1][0], dp[i-1][1]) + absDiff;
                
                // Case 3: Use "change letter" optimization
                // Previous character has surplus, current character has deficit
                if (i >= 1 && freq[i-1] > target && diff < 0) {
                    int surplusPrev = freq[i-1] - target;
                    int deficitCurr = -diff;
                    int common = Math.min(surplusPrev, deficitCurr);
                    dp[i][1] = Math.min(dp[i][1], dp[i-1][1] + absDiff - common);
                }
                // Previous character was cleared (had surplus), current character has deficit
                if (i >= 1 && freq[i-1] > 0 && diff < 0) {
                    int surplusPrev = freq[i-1];
                    int deficitCurr = -diff;
                    int common = Math.min(surplusPrev, deficitCurr);
                    dp[i][1] = Math.min(dp[i][1], dp[i-1][0] + absDiff - common);
                }
            }
            
            ans = Math.min(ans, Math.min(dp[25][0], dp[25][1]));
        }
        
        return ans;
    }
}