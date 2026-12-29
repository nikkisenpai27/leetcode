class Solution {
    public int resilientSubarray(int[] nums, int k) {
        int ans = 0;
        int cnt = 0;               // length of current run of identical remainders

        for (int i = 0; i < nums.length; i++) {
            int r = nums[i] % k;

            // extend the current run or start a new one
            if (i > 0 && nums[i - 1] % k == r) {
                cnt++;
            } else {
                cnt = 1;
            }

            // check whether a subarray of this length is resilient
            // (use long to avoid overflow when multiplying)
            if ((long) r * (cnt - 1) % k == 0) {
                ans = Math.max(ans, cnt);
            }
        }
        return ans;
    }
}