class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> valueToIndex = new HashMap<>(nums.length);

        for (int i = 0; i < nums.length; i++) {
            valueToIndex.put(nums[i], i);
        }

        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            int idx = valueToIndex.remove(oldVal);
            nums[idx] = newVal;
            valueToIndex.put(newVal, idx);
        }

        return nums;
    }
}