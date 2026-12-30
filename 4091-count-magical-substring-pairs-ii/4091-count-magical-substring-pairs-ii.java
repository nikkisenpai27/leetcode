class Solution {
    public long countMagicalPairs(String s) {
        int n = s.length();
        long[][] leftAtMost = computeAtMost(s);
        String rev = new StringBuilder(s).reverse().toString();
        long[][] rightAtMost = computeAtMost(rev);

        long ans = 0L;
        for (int j = 0; j < n - 1; j++) {
            int revIdx = n - 2 - j;
            for (int c = 1; c <= 26; c++) {
                long leftExact = leftAtMost[j][c] - leftAtMost[j][c - 1];
                long rightExact = rightAtMost[revIdx][c] - rightAtMost[revIdx][c - 1];
                ans += leftExact * rightExact;
            }
        }
        return ans;
    }

    // atMost[r][c] = length of longest substring ending at r with <= c distinct chars
    private long[][] computeAtMost(String s) {
        int n = s.length();
        long[][] atMost = new long[n][27];

        for (int k = 1; k <= 26; k++) {
            int[] freq = new int[26];
            int distinct = 0;
            int left = 0;

            for (int right = 0; right < n; right++) {
                int rChar = s.charAt(right) - 'a';
                if (freq[rChar]++ == 0) {
                    distinct++;
                }

                while (distinct > k) {
                    int lChar = s.charAt(left++) - 'a';
                    if (--freq[lChar] == 0) {
                        distinct--;
                    }
                }

                atMost[right][k] = right - left + 1L;
            }
        }

        return atMost;
    }
}