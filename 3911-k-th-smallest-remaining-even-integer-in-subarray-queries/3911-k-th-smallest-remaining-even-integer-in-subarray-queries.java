class Solution {
    public int[] kthRemainingInteger(int[] nums, int[][] queries) {
        int n = nums.length;
        int[] pref = new int[n + 1];
        for (int i = 0; i < n; i++) {
            pref[i + 1] = pref[i] + ((nums[i] & 1) == 0 ? 1 : 0);
        }

        int[] ans = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int l = queries[q][0];
            int r = queries[q][1];
            long k = queries[q][2];

            int lo = l;
            int hi = r;
            int bestIdx = l - 1;

            while (lo <= hi) {
                int mid = lo + (hi - lo) / 2;
                long removed = pref[mid + 1] - pref[l];
                if (nums[mid] / 2 < k + removed) {
                    bestIdx = mid;
                    lo = mid + 1;
                } else {
                    hi = mid - 1;
                }
            }

            long removed = (bestIdx >= l) ? (pref[bestIdx + 1] - pref[l]) : 0;
            ans[q] = (int) (2L * (k + removed));
        }

        return ans;
    }
}