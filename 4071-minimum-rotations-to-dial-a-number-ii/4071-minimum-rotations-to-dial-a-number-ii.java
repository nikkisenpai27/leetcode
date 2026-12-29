class Solution {
    public int minRotations(int n, String s) {
        int first = s.charAt(0) - '0';
        int last = s.charAt(n - 1) - '0';

        long internalCost = 0;
        for (int i = 1; i < n; i++) {
            int prev = s.charAt(i - 1) - '0';
            int curr = s.charAt(i) - '0';
            internalCost += dist(prev, curr);
        }

        // Option 1: No reversal
        long ans = dist(0, first) + internalCost;

        // Option 2: Reverse the entire string (k = 0)
        ans = Math.min(ans, dist(0, last) + internalCost);

        // Option 3: Reverse suffix s[k..n-1] for 1 <= k < n
        long baseWithFirst = dist(0, first) + internalCost;
        for (int k = 1; k < n; k++) {
            int prev = s.charAt(k - 1) - '0';
            int curr = s.charAt(k) - '0';
            long candidate = baseWithFirst - dist(prev, curr) + dist(prev, last);
            ans = Math.min(ans, candidate);
        }

        return (int) ans;
    }

    private int dist(int a, int b) {
        int diff = Math.abs(a - b);
        return Math.min(diff, 10 - diff);
    }
}