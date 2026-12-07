class Solution {
    public int minSwaps(int[] nums) {
        int n = nums.length;
        int evenCount = 0;
        long costEvenStart = 0; // Cost if evens occupy even indices (0, 2, 4...)
        long costOddStart = 0;  // Cost if odds occupy even indices (0, 2, 4...)
        
        int evenTarget = 0; // Next target index for an even number in even-start pattern
        int oddTarget = 0;  // Next target index for an odd number in odd-start pattern
        
        for (int i = 0; i < n; i++) {
            if (nums[i] % 2 == 0) {
                evenCount++;
                // In even-start pattern, this even goes to index 2 * (evenCount-1)
                costEvenStart += Math.abs(i - evenTarget);
                evenTarget += 2;
                
                // In odd-start pattern, this even goes to index 2 * (evenCount-1) + 1
                costOddStart += Math.abs(i - (evenTarget - 1));
            }
        }
        
        int oddCount = n - evenCount;
        
        // Impossible if counts differ by more than 1
        if (Math.abs(evenCount - oddCount) > 1) {
            return -1;
        }
        
        // If counts are equal, either pattern works; take the minimum
        if (evenCount == oddCount) {
            return (int) Math.min(costEvenStart, costOddStart);
        }
        // If evens are more, evens must start at index 0
        else if (evenCount > oddCount) {
            return (int) costEvenStart;
        }
        // If odds are more, odds must start at index 0
        else {
            return (int) costOddStart;
        }
    }
}