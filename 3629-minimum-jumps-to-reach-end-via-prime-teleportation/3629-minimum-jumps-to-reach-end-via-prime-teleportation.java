import java.util.*;

class Solution {
    public int minJumps(int[] nums) {
        int n = nums.length;
        if (n == 1) return 0;

        // 1. Build SPF (Smallest Prime Factor) sieve
        int maxVal = 0;
        for (int x : nums) maxVal = Math.max(maxVal, x);
        int[] spf = new int[maxVal + 1];
        for (int i = 0; i <= maxVal; i++) spf[i] = i;
        for (int i = 2; (long) i * i <= maxVal; i++) {
            if (spf[i] == i) {
                for (int j = i * i; j <= maxVal; j += i) {
                    if (spf[j] == j) spf[j] = i;
                }
            }
        }

        // 2. Map prime factors to indices (only for indices that are actually prime in nums)
        Map<Integer, List<Integer>> primeToIndices = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            Set<Integer> factors = new HashSet<>();
            while (x > 1) {
                int p = spf[x];
                factors.add(p);
                while (x % p == 0) x /= p;
            }
            for (int p : factors) {
                primeToIndices.computeIfAbsent(p, k -> new ArrayList<>()).add(i);
            }
        }

        // 3. BFS
        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(0);
        visited[0] = true;
        int steps = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int s = 0; s < size; s++) {
                int i = queue.poll();
                if (i == n - 1) return steps;

                // Adjacent moves
                if (i - 1 >= 0 && !visited[i - 1]) {
                    visited[i - 1] = true;
                    queue.offer(i - 1);
                }
                if (i + 1 < n && !visited[i + 1]) {
                    visited[i + 1] = true;
                    queue.offer(i + 1);
                }

                // Prime teleportation
                int val = nums[i];
                // Check if val is prime (spf[val] == val and val > 1)
                if (val > 1 && spf[val] == val && primeToIndices.containsKey(val)) {
                    List<Integer> targets = primeToIndices.get(val);
                    for (int j : targets) {
                        if (!visited[j]) {
                            visited[j] = true;
                            queue.offer(j);
                        }
                    }
                    // Clear the bucket to avoid processing this prime again
                    primeToIndices.remove(val);
                }
            }
            steps++;
        }

        return -1;
    }
}