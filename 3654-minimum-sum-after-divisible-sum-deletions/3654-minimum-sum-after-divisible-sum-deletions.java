import java.util.*;

class Solution {
    public long minArraySum(int[] nums, int k) {
        int n = nums.length;
        long[] bestDp = new long[k];
        Arrays.fill(bestDp, Long.MAX_VALUE);
        bestDp[0] = 0L;

        long prefixMod = 0L;
        long dp = 0L; // Minimum remaining sum for prefix of length i

        for (int num : nums) {
            prefixMod = (prefixMod + num) % k;

            // Option 1: Keep the current element
            long keep = dp + num;

            // Option 2: Delete a contiguous subarray ending here with sum divisible by k
            long deleteSubarray = bestDp[(int) prefixMod];

            dp = Math.min(keep, deleteSubarray);

            // Record the best remaining sum available for this remainder
            if (dp < bestDp[(int) prefixMod]) {
                bestDp[(int) prefixMod] = dp;
            }
        }

        return dp;
    }
}