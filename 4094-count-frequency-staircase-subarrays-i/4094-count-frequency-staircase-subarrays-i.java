class Solution {
    public int countStaircase(int[] nums) {
        int n = nums.length;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            Map<Integer, Integer> order = new HashMap<>();
            Map<Integer, Integer> cnt = new HashMap<>();
            int ok = 0;

            for (int j = i; j < n; j++) {
                int x = nums[j];
                if (!order.containsKey(x)) {
                    order.put(x, order.size() + 1);
                }

                int freq = cnt.getOrDefault(x, 0) + 1;
                cnt.put(x, freq);

                int rank = order.get(x);
                if (freq > rank) {
                    break;
                }
                if (freq == rank) {
                    ok++;
                }
                if (ok == order.size()) {
                    ans++;
                }
            }
        }

        return ans;
    }
}