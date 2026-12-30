class Solution {
    public int countStaircase(int[] nums) {
        int n = nums.length;
        
        // maximum number of distinct values possible in any staircase
        int mx = 1;
        while ((long) mx * (mx + 1) <= 2L * n) mx++;
        
        int limit = 0;
        for (int x : nums) if (x > limit) limit = x;
        
        int[] freq = new int[limit + 1];
        int[] req  = new int[limit + 1];   // required frequency = rank
        int ans = 0;
        
        for (int i = 0; i < n; i++) {
            int distinct = 0;
            int matched  = 0;          // how many values currently have freq == req
            int last     = i - 1;      // last index we touched (for reset)
            
            for (int j = i; j < n; j++) {
                int x = nums[j];
                
                if (freq[x] == 0) {                // first occurrence → new rank
                    distinct++;
                    if (distinct > mx) break;
                    req[x] = distinct;
                }
                
                freq[x]++;
                last = j;
                
                if (freq[x] > req[x]) break;       // already exceeded → impossible
                
                if (freq[x] == req[x]) matched++;  // just became perfect
                
                if (matched == distinct) ans++;    // whole window is a staircase
            }
            
            // reset only the cells we touched
            for (int k = i; k <= last; k++) {
                freq[nums[k]] = 0;
            }
        }
        return ans;
    }
}