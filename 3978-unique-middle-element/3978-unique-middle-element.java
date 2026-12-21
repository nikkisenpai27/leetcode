class Solution {
    public boolean isMiddleElementUnique(int[] nums) {
        int mid = nums.length / 2;
        int key = nums[mid];
        int cnt = 0;
        for (int x : nums) {
            if (x == key) {
                cnt++;
            }
        }
        return cnt == 1;
    }
}