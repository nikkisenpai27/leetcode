import java.util.*;

class Solution {
    public int minimumPairRemoval(int[] nums) {
        int n = nums.length;
        if (n < 2) return 0;
        
        // Doubly linked list: prev and next indices
        int[] prev = new int[n];
        int[] next = new int[n];
        long[] val = new long[n];
        boolean[] removed = new boolean[n];
        
        for (int i = 0; i < n; i++) {
            val[i] = nums[i];
            prev[i] = i - 1;
            next[i] = (i == n - 1) ? -1 : i + 1;
        }
        
        // Count initial inversions (adjacent pairs where left > right)
        int inversions = 0;
        for (int i = 0; i < n - 1; i++) {
            if (val[i] > val[i + 1]) inversions++;
        }
        
        // Priority queue stores {sum, leftIndex} for adjacent pairs
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) return Long.compare(a[0], b[0]);
            return Long.compare(a[1], b[1]); // leftmost tie-break
        });
        
        for (int i = 0; i < n - 1; i++) {
            pq.offer(new long[]{val[i] + val[i + 1], i});
        }
        
        int ops = 0;
        
        while (inversions > 0 && !pq.isEmpty()) {
            long[] top = pq.poll();
            long sum = top[0];
            int left = (int) top[1];
            
            // Lazy deletion: validate the pair is still valid
            if (removed[left]) continue;
            int right = next[left];
            if (right == -1 || removed[right]) continue;
            if (val[left] + val[right] != sum) continue;
            
            // --- Remove old inversion contributions ---
            int pre = prev[left];
            int nxt = next[right];
            
            // Pair (left, right)
            if (val[left] > val[right]) inversions--;
            
            // Pair (pre, left) if pre exists
            if (pre != -1 && val[pre] > val[left]) inversions--;
            
            // Pair (right, nxt) if nxt exists
            if (nxt != -1 && val[right] > val[nxt]) inversions--;
            
            // --- Perform merge: left absorbs right ---
            val[left] = sum;
            removed[right] = true;
            next[left] = nxt;
            if (nxt != -1) prev[nxt] = left;
            
            // --- Add new inversion contributions ---
            // New pair (pre, left)
            if (pre != -1 && val[pre] > val[left]) inversions++;
            
            // New pair (left, nxt)
            if (nxt != -1 && val[left] > val[nxt]) inversions++;
            
            ops++;
            
            // Push new pairs into heap
            if (pre != -1) {
                pq.offer(new long[]{val[pre] + val[left], pre});
            }
            if (nxt != -1) {
                pq.offer(new long[]{val[left] + val[nxt], left});
            }
        }
        
        return ops;
    }
}