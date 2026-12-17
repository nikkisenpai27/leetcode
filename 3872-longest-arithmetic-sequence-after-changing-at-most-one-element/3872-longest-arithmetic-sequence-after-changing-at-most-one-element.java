import java.util.Arrays;

class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] d = new int[n];
        for (int i = 1; i < n; i++) {
            d[i] = nums[i] - nums[i - 1];
        }

        // leftEnd[i]: longest arithmetic subarray ending at i
        // rightStart[i]: longest arithmetic subarray starting at i
        int[] leftEnd = new int[n];
        int[] rightStart = new int[n];
        Arrays.fill(leftEnd, 2);
        Arrays.fill(rightStart, 2);
        leftEnd[0] = 1;
        rightStart[n - 1] = 1;

        int ans = 2;

        for (int i = 2; i < n; i++) {
            if (d[i] == d[i - 1]) {
                leftEnd[i] = leftEnd[i - 1] + 1;
            }
            ans = Math.max(ans, leftEnd[i]);
        }

        for (int i = n - 3; i >= 0; i--) {
            if (d[i + 1] == d[i + 2]) {
                rightStart[i] = rightStart[i + 1] + 1;
            }
            ans = Math.max(ans, rightStart[i]);
        }

        for (int i = 0; i < n; i++) {
            // Replace nums[i] to extend left arithmetic subarray
            if (i > 0) {
                ans = Math.max(ans, leftEnd[i - 1] + 1);
            }
            // Replace nums[i] to extend right arithmetic subarray
            if (i + 1 < n) {
                ans = Math.max(ans, rightStart[i + 1] + 1);
            }
            // Replace nums[i] to bridge left and right arithmetic subarrays
            if (i > 0 && i < n - 1) {
                int span = nums[i + 1] - nums[i - 1];
                if (span % 2 == 0) {
                    int diff = span / 2;
                    int len = 3; // nums[i - 1], new nums[i], nums[i + 1]
                    if (i > 1 && d[i - 1] == diff) {
                        len += leftEnd[i - 1] - 1;
                    }
                    if (i < n - 2 && d[i + 2] == diff) {
                        len += rightStart[i + 1] - 1;
                    }
                    ans = Math.max(ans, len);
                }
            }
        }

        return ans;
    }
}