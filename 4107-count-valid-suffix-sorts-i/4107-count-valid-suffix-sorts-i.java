class Solution {
    public int countSuffix(int[] nums, int[] target) {
        int n = nums.length;

        Map<Integer, Integer> freqDiff = new HashMap<>();
        for (int i = 0; i < n; i++) {
            freqDiff.put(nums[i], freqDiff.getOrDefault(nums[i], 0) + 1);
            freqDiff.put(target[i], freqDiff.getOrDefault(target[i], 0) - 1);
        }
        for (int count : freqDiff.values()) {
            if (count != 0) {
                return 0;
            }
        }

        int firstDiff = n - 1;
        for (int i = 0; i < n; i++) {
            if (nums[i] != target[i]) {
                firstDiff = i;
                break;
            }
        }

        int minStart = 0;
        for (int i = n - 1; i > 0; i--) {
            if (target[i] > target[i - 1]) {
                minStart = i;
                break;
            }
        }

        return Math.max(0, firstDiff - minStart + 1);
    }
}