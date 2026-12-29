class Solution {
    public int[] maxProductPair(int[] nums, int target) {
        Map<Integer, Integer> pos = new HashMap<>();
        int mx = Integer.MIN_VALUE;
        int[] ans = {-1, -1};
        
        for (int i = 0; i < nums.length; ++i) {
            int x = nums[i], y = target - x;
            
            // x != y ensures the two values are different
            // pos.containsKey(y) ensures the complement has appeared before
            if (x != y && pos.containsKey(y) && x * y > mx) {
                int j = pos.get(y);
                mx = x * y;
                // Ensure nums[i] > nums[j], i.e., larger value's index comes first
                ans = x > y ? new int[]{i, j} : new int[]{j, i};
            }
            
            pos.put(x, i); // Record the latest position of the current value
        }
        
        return ans;
    }
}