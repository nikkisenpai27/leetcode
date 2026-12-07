class Solution {
    public long maximumProduct(int[] nums, int m) {
        long ans = Long.MIN_VALUE;
        int maxFirst = Integer.MIN_VALUE;
        int minFirst = Integer.MAX_VALUE;

        // i is the index of the last element of the subsequence
        for (int i = m - 1; i < nums.length; i++) {
            // The new valid "first" element index that just entered the window
            int firstIdx = i - m + 1;
            
            maxFirst = Math.max(maxFirst, nums[firstIdx]);
            minFirst = Math.min(minFirst, nums[firstIdx]);

            // Check both max and min first values against the current last value
            ans = Math.max(ans, Math.max(1L * nums[i] * maxFirst, 1L * nums[i] * minFirst));
        }
        return ans;
    }
}