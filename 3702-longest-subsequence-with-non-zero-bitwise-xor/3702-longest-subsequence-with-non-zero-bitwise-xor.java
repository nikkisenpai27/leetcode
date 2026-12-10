class Solution {
    public int longestSubsequence(int[] nums) {
        int totalXor = 0;
        boolean hasNonZero = false;
        
        for (int num : nums) {
            totalXor ^= num;
            if (num != 0) {
                hasNonZero = true;
            }
        }
        
        // Case 1: Total XOR is non-zero, the whole array works
        if (totalXor != 0) {
            return nums.length;
        }
        
        // Case 2: All elements are zero, no valid subsequence
        if (!hasNonZero) {
            return 0;
        }
        
        // Case 3: Total XOR is zero but non-zero elements exist
        // Remove one non-zero element to make XOR non-zero
        return nums.length - 1;
    }
}