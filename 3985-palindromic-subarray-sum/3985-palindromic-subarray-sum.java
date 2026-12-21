class Solution {
    public long getSum(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        long ans = 0L;

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
            if (nums[i] > ans) {
                ans = nums[i];
            }
        }

        // Odd-length palindromes centered at i
        int[] d1 = new int[n];
        int l = 0, r = -1;
        for (int i = 0; i < n; i++) {
            int k = (i > r) ? 1 : Math.min(d1[l + r - i], r - i + 1);
            while (i - k >= 0 && i + k < n && nums[i - k] == nums[i + k]) {
                k++;
            }
            d1[i] = k;
            if (i + k - 1 > r) {
                l = i - k + 1;
                r = i + k - 1;
            }
            long sum = prefix[i + k] - prefix[i - k + 1];
            if (sum > ans) {
                ans = sum;
            }
        }

        // Even-length palindromes centered between i - 1 and i
        int[] d2 = new int[n];
        l = 0;
        r = -1;
        for (int i = 0; i < n; i++) {
            int k = (i > r) ? 0 : Math.min(d2[l + r - i + 1], r - i + 1);
            while (i - k - 1 >= 0 && i + k < n && nums[i - k - 1] == nums[i + k]) {
                k++;
            }
            d2[i] = k;
            if (i + k - 1 > r) {
                l = i - k;
                r = i + k - 1;
            }
            if (k > 0) {
                long sum = prefix[i + k] - prefix[i - k];
                if (sum > ans) {
                    ans = sum;
                }
            }
        }

        return ans;
    }
}