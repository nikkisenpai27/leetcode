class Solution {
    public long maxProduct(int[] nums) {
        long min1 = Long.MAX_VALUE, min2 = Long.MAX_VALUE;
        long max1 = Long.MIN_VALUE, max2 = Long.MIN_VALUE;

        for (int num : nums) {
            long val = num;
            if (val <= min1) {
                min2 = min1;
                min1 = val;
            } else if (val < min2) {
                min2 = val;
            }

            if (val >= max1) {
                max2 = max1;
                max1 = val;
            } else if (val > max2) {
                max2 = val;
            }
        }

        final long bound = 100_000L;
        long option1 = min1 * min2 * bound;
        long option2 = max1 * max2 * bound;
        long option3 = -min1 * max1 * bound;

        return Math.max(option1, Math.max(option2, option3));
    }
}