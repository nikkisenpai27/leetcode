import java.util.ArrayList;
import java.util.List;

class Solution {
    private List<Integer>[] children;
    private int[] cost;
    private long[] subtreeMaxSum;
    private int ans = 0;

    public int minIncrease(int n, int[][] edges, int[] cost) {
        this.cost = cost;
        this.subtreeMaxSum = new long[n];
        
        // Build adjacency list
        List<Integer>[] adj = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }
        for (int[] e : edges) {
            adj[e[0]].add(e[1]);
            adj[e[1]].add(e[0]);
        }
        
        // Convert to children lists via DFS from root 0
        children = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            children[i] = new ArrayList<>();
        }
        buildTree(adj, 0, -1);
        
        // Post-order DFS to compute answer
        dfs(0);
        return ans;
    }
    
    private void buildTree(List<Integer>[] adj, int node, int parent) {
        for (int next : adj[node]) {
            if (next != parent) {
                children[node].add(next);
                buildTree(adj, next, node);
            }
        }
    }
    
    private long dfs(int node) {
        long maxChildSum = 0;
        int childCount = 0;
        
        // First pass: compute max subtree sum among children
        for (int child : children[node]) {
            long childSum = dfs(child);
            maxChildSum = Math.max(maxChildSum, childSum);
            childCount++;
        }
        
        // Second pass: count children that need an increment
        for (int child : children[node]) {
            if (subtreeMaxSum[child] < maxChildSum) {
                ans++;
            }
        }
        
        // The max path sum from this node down to a leaf
        subtreeMaxSum[node] = cost[node] + maxChildSum;
        return subtreeMaxSum[node];
    }
}