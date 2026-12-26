class Solution {
    public int countRatioSubarrays(int[] nums, int a, int b) {
        int n = nums.length;
        int ans = 0;
        long la = a;
        long lb = b;

        for (int i = 0; i < n; i++) {
            int odd = 0;
            for (int j = i; j < n; j++) {
                if ((nums[j] & 1) == 1) {
                    odd++;
                }
                int even = (j - i + 1) - odd;
                if (odd > 0 && (long) even * lb <= (long) odd * la) {
                    ans++;
                }
            }
        }

        return ans;
    }
}