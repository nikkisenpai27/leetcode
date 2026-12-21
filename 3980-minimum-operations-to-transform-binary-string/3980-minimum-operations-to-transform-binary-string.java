class Solution {
    public int minOperations(String s1, String s2) {
        int n = s1.length();
        char[] a = s1.toCharArray();
        char[] b = s2.toCharArray();

        if (n == 1 && a[0] == '1' && b[0] == '0') {
            return -1;
        }

        int ops = 0;
        for (int i = 0; i < n; i++) {
            if (a[i] == b[i]) {
                continue;
            }
            if (a[i] == '0') {
                // Need '1': flip a[i] to '1'
                a[i] = '1';
                ops++;
            } else {
                // Need '0' at a[i] == '1'
                if (i + 1 < n && a[i + 1] == '1') {
                    // Pair with adjacent '1' to clear both in 1 op
                    a[i] = '0';
                    a[i + 1] = '0';
                    ops++;
                } else if (i + 1 < n) {
                    // Raise a[i + 1] to '1', then clear (i, i + 1) -> "00"
                    a[i] = '0';
                    a[i + 1] = '0';
                    ops += 2;
                } else {
                    // Trailing index: borrow from left via 0->1, 11->00, then restore if needed
                    a[i] = '0';
                    ops += 2;
                }
            }
        }

        return ops;
    }
}