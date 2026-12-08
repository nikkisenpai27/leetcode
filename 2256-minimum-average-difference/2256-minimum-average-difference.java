class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        int minIndex = 0;
        long minDiff = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            long leftAvg = leftSum / (i + 1);

            long rightAvg = 0;
            int rightCount = n - i - 1;
            if (rightCount > 0) {
                long rightSum = totalSum - leftSum;
                rightAvg = rightSum / rightCount;
            }

            long diff = Math.abs(leftAvg - rightAvg);

            // Only update if strictly smaller to keep the smallest index on ties
            if (diff < minDiff) {
                minDiff = diff;
                minIndex = i;
            }
        }

        return minIndex;
    }
}