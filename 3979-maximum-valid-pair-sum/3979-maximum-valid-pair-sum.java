class Solution {
    public int maxValidPairSum(int[] nums, int k) {
        int n = nums.length;
        int bestLeft = nums[0];
        int ans = Integer.MIN_VALUE;

        for (int j = k; j < n; j++) {
            if (nums[j - k] > bestLeft) {
                bestLeft = nums[j - k];
            }
            int sum = bestLeft + nums[j];
            if (sum > ans) {
                ans = sum;
            }
        }

        return ans;
    }
}