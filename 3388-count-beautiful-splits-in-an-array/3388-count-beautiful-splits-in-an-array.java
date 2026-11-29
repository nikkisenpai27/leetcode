class Solution {
    public int beautifulSplits(int[] nums) {
        int n = nums.length;
        // lcp[i][j] = length of longest common prefix of nums[i:] and nums[j:]
        int[][] lcp = new int[n + 1][n + 1];

        // Build LCP table backwards
        for (int i = n - 1; i >= 0; i--) {
            for (int j = n - 1; j > i; j--) {
                if (nums[i] == nums[j]) {
                    lcp[i][j] = lcp[i + 1][j + 1] + 1;
                }
            }
        }

        int ans = 0;

        // i = end of nums1 (exclusive), j = end of nums2 (exclusive)
        // nums1 = [0, i), nums2 = [i, j), nums3 = [j, n)
        for (int i = 1; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                int len1 = i;
                int len2 = j - i;
                int len3 = n - j;

                // Condition 1: nums1 is prefix of nums2
                boolean cond1 = (len1 <= len2) && (lcp[0][i] >= len1);

                // Condition 2: nums2 is prefix of nums3
                boolean cond2 = (len2 <= len3) && (lcp[i][j] >= len2);

                if (cond1 || cond2) {
                    ans++;
                }
            }
        }

        return ans;
    }
}