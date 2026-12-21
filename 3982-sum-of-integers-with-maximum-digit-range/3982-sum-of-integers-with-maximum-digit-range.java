class Solution {
    public int maxDigitRange(int[] nums) {
        int ans = 0;
        int maxRange = 0;
        
        for (int x : nums) {
            int minDigit = 10;
            int maxDigit = 0;
            int y = x;
            
            // Extract each digit and find min and max
            while (y > 0) {
                int d = y % 10;
                minDigit = Math.min(minDigit, d);
                maxDigit = Math.max(maxDigit, d);
                y /= 10;
            }
            
            int range = maxDigit - minDigit;
            
            if (range > maxRange) {
                maxRange = range;
                ans = x;          // Reset sum to current number
            } else if (range == maxRange) {
                ans += x;         // Accumulate
            }
        }
        
        return ans;
    }
}