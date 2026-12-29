class Solution {
    public int resilientSubarray(int[] nums, int k) {
        int ans = 0;
        int cnt = 0;                       // current run length of same remainder

        for (int i = 0; i < nums.length; i++) {
            int r = nums[i] % k;

            // extend the run or start a new one
            if (i > 0 && nums[i - 1] % k == r) {
                cnt++;
            } else {
                cnt = 1;
            }

            // (r * (cnt - 1)) % k == 0  (use long to avoid overflow)
            if ((long) r * (cnt - 1) % k == 0) {
                ans = Math.max(ans, cnt);
            }
        }
        return ans;
    }
}