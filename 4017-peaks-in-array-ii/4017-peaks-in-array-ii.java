class Solution {
    private static class Node {
        int len;
        int pref;
        int suf;
        long bad;

        Node(int len, int pref, int suf, long bad) {
            this.len = len;
            this.pref = pref;
            this.suf = suf;
            this.bad = bad;
        }
    }

    private int n;
    private int[] peak;
    private Node[] seg;

    public long[] countOfPeaks(int[] nums, int[][] queries) {
        n = nums.length;
        peak = new int[n];
        for (int i = 1; i < n - 1; i++) {
            if (nums[i] > nums[i - 1] && nums[i] > nums[i + 1]) {
                peak[i] = 1;
            }
        }

        seg = new Node[4 * n];
        build(1, 0, n - 1);

        List<Long> res = new ArrayList<>();
        for (int[] q : queries) {
            if (q[0] == 1) {
                int l = q[1];
                int r = q[2];
                int len = r - l + 1;
                if (len < 3) {
                    res.add(0L);
                    continue;
                }
                long total = (long) (len - 1) * (len - 2) / 2;
                Node inside = query(1, 0, n - 1, l + 1, r - 1);
                res.add(total - inside.bad);
            } else {
                int idx = q[1];
                nums[idx] = q[2];
                for (int i = idx - 1; i <= idx + 1; i++) {
                    if (i > 0 && i < n - 1) {
                        int np = (nums[i] > nums[i - 1] && nums[i] > nums[i + 1]) ? 1 : 0;
                        if (np != peak[i]) {
                            peak[i] = np;
                            update(1, 0, n - 1, i);
                        }
                    }
                }
            }
        }

        long[] ans = new long[res.size()];
        for (int i = 0; i < res.size(); i++) {
            ans[i] = res.get(i);
        }
        return ans;
    }

    private Node makeLeaf(int isPeak) {
        if (isPeak == 1) {
            return new Node(1, 0, 0, 0L);
        }
        return new Node(1, 1, 1, 1L);
    }

    private Node merge(Node a, Node b) {
        if (a == null) return b;
        if (b == null) return a;

        int len = a.len + b.len;
        int pref = (a.pref == a.len) ? a.len + b.pref : a.pref;
        int suf = (b.suf == b.len) ? b.len + a.suf : b.suf;

        long bad = a.bad + b.bad;
        if (a.suf > 0 && b.pref > 0) {
            long left = a.suf;
            long right = b.pref;
            bad -= left * (left + 1) / 2;
            bad -= right * (right + 1) / 2;
            long merged = left + right;
            bad += merged * (merged + 1) / 2;
        }
        return new Node(len, pref, suf, bad);
    }

    private void build(int node, int l, int r) {
        if (l == r) {
            seg[node] = makeLeaf(peak[l]);
            return;
        }
        int mid = l + (r - l) / 2;
        build(node * 2, l, mid);
        build(node * 2 + 1, mid + 1, r);
        seg[node] = merge(seg[node * 2], seg[node * 2 + 1]);
    }

    private void update(int node, int l, int r, int idx) {
        if (l == r) {
            seg[node] = makeLeaf(peak[idx]);
            return;
        }
        int mid = l + (r - l) / 2;
        if (idx <= mid) {
            update(node * 2, l, mid, idx);
        } else {
            update(node * 2 + 1, mid + 1, r, idx);
        }
        seg[node] = merge(seg[node * 2], seg[node * 2 + 1]);
    }

    private Node query(int node, int l, int r, int ql, int qr) {
        if (ql > qr) {
            return null;
        }
        if (ql <= l && r <= qr) {
            return seg[node];
        }
        int mid = l + (r - l) / 2;
        Node left = (ql <= mid) ? query(node * 2, l, mid, ql, qr) : null;
        Node right = (qr > mid) ? query(node * 2 + 1, mid + 1, r, ql, qr) : null;
        return merge(left, right);
    }
}