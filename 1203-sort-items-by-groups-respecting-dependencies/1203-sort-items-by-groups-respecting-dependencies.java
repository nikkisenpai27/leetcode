import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. Assign unique group IDs to ungrouped items
        int totalGroups = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = totalGroups++;
            }
        }

        // 2. Build the group-level dependency graph
        List<List<Integer>> groupGraph = new ArrayList<>();
        int[] groupIndegree = new int[totalGroups];
        for (int i = 0; i < totalGroups; i++) {
            groupGraph.add(new ArrayList<>());
        }

        // 3. Build the item-level dependency graph (only for items within the same group)
        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                if (group[i] == group[prev]) {
                    // Same group -> item dependency
                    itemGraph.get(prev).add(i);
                    itemIndegree[i]++;
                } else {
                    // Different groups -> group dependency
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // 4. Topological sort for groups
        List<Integer> groupOrder = topologicalSort(groupGraph, groupIndegree, totalGroups);
        if (groupOrder.size() != totalGroups) {
            return new int[0]; // Cycle detected in group dependencies
        }

        // 5. For each group in order, topologically sort its items
        List<Integer> result = new ArrayList<>();
        for (int g : groupOrder) {
            List<Integer> itemsInGroup = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                if (group[i] == g) {
                    itemsInGroup.add(i);
                }
            }

            // Map original item IDs to local indices for the sub-graph
            Map<Integer, Integer> localIndex = new HashMap<>();
            for (int i = 0; i < itemsInGroup.size(); i++) {
                localIndex.put(itemsInGroup.get(i), i);
            }

            // Build local item graph for this group
            List<List<Integer>> localItemGraph = new ArrayList<>();
            int[] localIndegree = new int[itemsInGroup.size()];
            for (int i = 0; i < itemsInGroup.size(); i++) {
                localItemGraph.add(new ArrayList<>());
            }

            for (int item : itemsInGroup) {
                for (int prev : beforeItems.get(item)) {
                    // Only consider dependencies within the same group
                    if (group[prev] == g) {
                        int u = localIndex.get(prev);
                        int v = localIndex.get(item);
                        localItemGraph.get(u).add(v);
                        localIndegree[v]++;
                    }
                }
            }

            // Topological sort for items within the group
            List<Integer> sortedLocalOrder = topologicalSort(localItemGraph, localIndegree, itemsInGroup.size());
            if (sortedLocalOrder.size() != itemsInGroup.size()) {
                return new int[0]; // Cycle detected within a group's items
            }

            // Map local indices back to original item IDs and add to result
            for (int localIdx : sortedLocalOrder) {
                result.add(itemsInGroup.get(localIdx));
            }
        }

        // Convert List<Integer> to int[]
        return result.stream().mapToInt(i -> i).toArray();
    }

    // Generic Kahn's algorithm for topological sort
    private List<Integer> topologicalSort(List<List<Integer>> graph, int[] indegree, int size) {
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);
            for (int next : graph.get(curr)) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return order;
    }
}