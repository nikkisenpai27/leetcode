import java.util.*;

class Solution {
    private static final int MAX_VAL = 100_000;
    private static final int[] SQUARE_FREE = buildSquareFree();

    private static int[] buildSquareFree() {
        int[] spf = new int[MAX_VAL + 1];
        for (int i = 2; i <= MAX_VAL; i++) {
            if (spf[i] == 0) {
                for (int j = i; j <= MAX_VAL; j += i) {
                    if (spf[j] == 0) {
                        spf[j] = i;
                    }
                }
            }
        }

        int[] sqFree = new int[MAX_VAL + 1];
        sqFree[1] = 1;
        for (int x = 2; x <= MAX_VAL; x++) {
            int p = spf[x];
            int prev = x / p;
            if (sqFree[prev] % p == 0) {
                sqFree[x] = sqFree[prev] / p;
            } else {
                sqFree[x] = sqFree[prev] * p;
            }
        }
        return sqFree;
    }

    public long sumOfAncestors(int n, int[][] edges, int[] nums) {
        List<Integer>[] tree = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            tree[i] = new ArrayList<>();
        }
        for (int[] edge : edges) {
            tree[edge[0]].add(edge[1]);
            tree[edge[1]].add(edge[0]);
        }

        int[] freq = new int[MAX_VAL + 1];
        long[] ans = new long[1];
        dfs(0, -1, tree, nums, freq, ans);
        return ans[0];
    }

    private void dfs(int u, int parent, List<Integer>[] tree, int[] nums, int[] freq, long[] ans) {
        int key = SQUARE_FREE[nums[u]];
        if (u != 0) {
            ans[0] += freq[key];
        }

        freq[key]++;
        for (int v : tree[u]) {
            if (v != parent) {
                dfs(v, u, tree, nums, freq, ans);
            }
        }
        freq[key]--;
    }
}