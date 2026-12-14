class Solution {
    private static class Node {
        Node left, right;
        int count;
        long sum;

        Node(int count, long sum) {
            this.count = count;
            this.sum = sum;
        }

        Node(Node left, Node right, int count, long sum) {
            this.left = left;
            this.right = right;
            this.count = count;
            this.sum = sum;
        }
    }

    private int m;
    private long[] sortedQ;
    private Node[] roots;

    public long[] minOperations(int[] nums, int k, int[][] queries) {
        int n = nums.length;
        long[] q = new long[n];
        long[] qPref = new long[n + 1];
        int[] badPref = new int[n + 1];

        for (int i = 0; i < n; i++) {
            q[i] = nums[i] / (long) k;
            qPref[i + 1] = qPref[i] + q[i];
            if (i > 0) {
                int bad = (nums[i] % k != nums[i - 1] % k) ? 1 : 0;
                badPref[i + 1] = badPref[i] + bad;
            }
        }

        // Coordinate compression for q
        sortedQ = Arrays.stream(q).distinct().sorted().toArray();
        m = sortedQ.length;

        roots = new Node[n + 1];
        roots[0] = buildEmpty(0, m - 1);
        for (int i = 0; i < n; i++) {
            int idx = Arrays.binarySearch(sortedQ, q[i]);
            roots[i + 1] = update(roots[i], 0, m - 1, idx, q[i]);
        }

        int qLen = queries.length;
        long[] ans = new long[qLen];

        for (int qi = 0; qi < qLen; qi++) {
            int l = queries[qi][0];
            int r = queries[qi][1];

            // Check if all elements in [l, r] share the same remainder mod k
            if (badPref[r + 1] - badPref[l + 1] > 0) {
                ans[qi] = -1L;
                continue;
            }

            int len = r - l + 1;
            if (len == 1) {
                ans[qi] = 0L;
                continue;
            }

            int rank = (len + 1) / 2;
            ans[qi] = queryMinOps(roots[l], roots[r + 1], len, rank, qPref[r + 1] - qPref[l]);
        }

        return ans;
    }

    private Node buildEmpty(int vl, int vr) {
        if (vl == vr) {
            return new Node(0, 0L);
        }
        int mid = vl + (vr - vl) / 2;
        return new Node(buildEmpty(vl, mid), buildEmpty(mid + 1, vr), 0, 0L);
    }

    private Node update(Node prev, int vl, int vr, int pos, long val) {
        if (vl == vr) {
            return new Node(prev.count + 1, prev.sum + val);
        }
        int mid = vl + (vr - vl) / 2;
        if (pos <= mid) {
            Node newLeft = update(prev.left, vl, mid, pos, val);
            return new Node(newLeft, prev.right, prev.count + 1, prev.sum + val);
        } else {
            Node newRight = update(prev.right, mid + 1, vr, pos, val);
            return new Node(prev.left, newRight, prev.count + 1, prev.sum + val);
        }
    }

    private long queryMinOps(Node leftRoot, Node rightRoot, int len, int rank, long sAll) {
        int vl = 0, vr = m - 1;
        int remRank = rank;
        int lessCount = 0;
        long lessSum = 0L;

        while (vl < vr) {
            int mid = vl + (vr - vl) / 2;
            int leftCount = rightRoot.left.count - leftRoot.left.count;
            long leftSum = rightRoot.left.sum - leftRoot.left.sum;

            if (remRank <= leftCount) {
                leftRoot = leftRoot.left;
                rightRoot = rightRoot.left;
                vr = mid;
            } else {
                lessCount += leftCount;
                lessSum += leftSum;
                remRank -= leftCount;
                leftRoot = leftRoot.right;
                rightRoot = rightRoot.right;
                vl = mid + 1;
            }
        }

        long medQ = sortedQ[vl];
        long cLeft = lessCount + (long) remRank;
        long sLeft = lessSum + remRank * medQ;
        long cRight = len - cLeft;

        long leftCost = cLeft * medQ - sLeft;
        long rightCost = (sAll - sLeft) - cRight * medQ;
        return leftCost + rightCost;
    }
}