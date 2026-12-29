class Solution {
    private long ans;

    public int minInversions(String[] words, int[] target) {
        int n = target.length;
        int[] pos = new int[n];
        for (int i = 0; i < n; i++) {
            pos[target[i]] = i;
        }

        Node root = new Node();
        for (int i = 0; i < n; i++) {
            Node cur = root;
            for (char c : words[i].toCharArray()) {
                int idx = c - 'a';
                if (cur.son[idx] == null) cur.son[idx] = new Node();
                cur = cur.son[idx];
            }
            cur.pos = pos[i] + 1;          // +1 so that 0 means “not a word end”
        }

        ans = 0;
        dfs(root);
        return (int) ans;
    }

    private List<Integer> dfs(Node node) {
        List<List<Integer>> children = new ArrayList<>();
        for (Node s : node.son) {
            if (s != null) children.add(dfs(s));
        }

        int m = children.size();
        if (m == 0) {
            List<Integer> res = new ArrayList<>();
            if (node.pos > 0) res.add(node.pos);
            return res;
        }

        // inv[i][j] = inversions when child i is placed before child j
        int[][] inv = new int[m][m];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                if (i != j) inv[i][j] = calcInversions(children.get(i), children.get(j));
            }
        }

        // sumInv[j][mask] = total inversions of placing j after all children in mask
        int U = 1 << m;
        int[][] sumInv = new int[m][U];
        for (int j = 0; j < m; j++) {
            int[] total = new int[U];
            for (int i = 0; i < m; i++) {
                int high = 1 << i;
                for (int mask = 0; mask < high; mask++) {
                    total[high | mask] = total[mask] + inv[i][j];
                }
            }
            sumInv[j] = total;
        }

        // subset DP for the best ordering of the m children
        long[] f = new long[U];
        Arrays.fill(f, Long.MAX_VALUE / 2);
        f[0] = 0;
        for (int s = 0; s < U; s++) {
            for (int j = 0; j < m; j++) {
                if ((s & (1 << j)) == 0) {
                    int ns = s | (1 << j);
                    f[ns] = Math.min(f[ns], f[s] + sumInv[j][s]);
                }
            }
        }
        ans += f[U - 1];

        // merge current node + all children
        List<Integer> res = new ArrayList<>();
        int curPos = node.pos;
        if (curPos > 0) res.add(curPos);

        for (List<Integer> sub : children) {
            if (curPos > 0) {
                // number of values in sub that are < curPos
                ans += lowerBound(sub, curPos);
            }
            res.addAll(sub);
        }
        Collections.sort(res);
        return res;
    }

    // count inversions when sorted list a appears before sorted list b
    private int calcInversions(List<Integer> a, List<Integer> b) {
        int n = a.size(), m = b.size();
        int i = 0, j = 0, inv = 0;
        while (i < n && j < m) {
            if (a.get(i) > b.get(j)) {
                inv += n - i;
                j++;
            } else {
                i++;
            }
        }
        return inv;
    }

    private int lowerBound(List<Integer> list, int key) {
        int lo = 0, hi = list.size();
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (list.get(mid) < key) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }

    static class Node {
        Node[] son = new Node[10];
        int pos;                       // 0 = not a word end
    }
}