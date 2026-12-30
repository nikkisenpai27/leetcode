class Solution {
    public long maximizeSum(int[] nums, int k) {
        int n = nums.length;
        long total = 0L;
        long[] gains = new long[n];

        for (int i = 0; i < n; i++) {
            int x = nums[i];
            total += x;
            gains[i] = maxRearrangement(x) - x;
        }

        Arrays.sort(gains);
        for (int i = 0; i < k; i++) {
            total += gains[n - 1 - i];
        }

        return total;
    }

    private long maxRearrangement(int x) {
        int[] freq = new int[10];
        while (x > 0) {
            freq[x % 10]++;
            x /= 10;
        }

        long best = 0L;
        for (int d = 9; d >= 0; d--) {
            while (freq[d] > 0) {
                best = best * 10 + d;
                freq[d]--;
            }
        }
        return best;
    }
}