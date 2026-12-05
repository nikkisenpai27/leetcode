import java.util.*;

class Solution {
    private int n, k, limit;
    private Map<String, Integer> memo;

    public int maxProduct(int[] nums, int k, int limit) {
        this.n = nums.length;
        this.k = k;
        this.limit = limit;
        this.memo = new HashMap<>();

        // Quick impossibility check: maximum possible absolute alternating sum
        int sum = 0;
        for (int num : nums) sum += num;
        if (sum < Math.abs(k)) return -1;

        // State: index, current product, current alternating sum, next sign (1 for +, -1 for -), taken flag
        return dfs(0, 1L, 0, 1, 0, nums);
    }

    private int dfs(int idx, long prod, int altSum, int sign, int taken, int[] nums) {
        if (idx == n) {
            if (taken == 1 && altSum == k && prod <= limit) {
                return (int) prod;
            }
            return -1;
        }

        // Cap product to avoid overflow and unnecessary states
        if (prod > limit) {
            // Still need to explore taking zeros later, but positive product branch can be capped
        }

        String key = idx + "," + prod + "," + altSum + "," + sign + "," + taken;
        if (memo.containsKey(key)) return memo.get(key);

        // Option 1: Skip current element
        int skip = dfs(idx + 1, prod, altSum, sign, taken, nums);

        // Option 2: Take current element
        long newProd = prod * nums[idx];
        // Cap product at limit + 1 to prevent overflow and prune
        if (newProd > limit) newProd = limit + 1L;
        int newAltSum = altSum + sign * nums[idx];
        int take = dfs(idx + 1, newProd, newAltSum, -sign, 1, nums);

        int result = Math.max(skip, take);
        memo.put(key, result);
        return result;
    }
}