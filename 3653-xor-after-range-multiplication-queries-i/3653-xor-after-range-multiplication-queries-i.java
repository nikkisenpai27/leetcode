class Solution {
    public int xorAfterQueries(int[] nums, int[][] queries) {
        int MOD = 1_000_000_007;
        
        // Process each query
        for (int[] q : queries) {
            int l = q[0];
            int r = q[1];
            int k = q[2];
            int v = q[3];
            
            // Update elements at indices l, l+k, l+2k, ... up to r
            for (int i = l; i <= r; i += k) {
                nums[i] = (int) (((long) nums[i] * v) % MOD);
            }
        }
        
        // Calculate the XOR of all elements
        int result = 0;
        for (int num : nums) {
            result ^= num;
        }
        return result;
    }
}