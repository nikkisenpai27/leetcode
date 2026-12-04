class Solution {
    public int longestPalindrome(String s, String t) {
        int n = s.length(), m = t.length();
        
        // 1. Preprocessing: Calculate the longest palindrome length starting at each position of s
        // p1[i] represents the length of the longest palindrome substring starting at index i in s
        int[] p1 = new int[n + 1];
        for (int i = 0; i < n; i++) {
            p1[i] = Math.max(p1[i], 1); // Single character
            // Odd length
            for (int l = i, r = i; l >= 0 && r < n && s.charAt(l) == s.charAt(r); l--, r++) {
                p1[l] = Math.max(p1[l], r - l + 1);
            }
            // Even length
            for (int l = i, r = i + 1; l >= 0 && r < n && s.charAt(l) == s.charAt(r); l--, r++) {
                p1[l] = Math.max(p1[l], r - l + 1);
            }
        }
        
        // 2. Preprocessing: Calculate the longest palindrome length ending at each position of t
        // p2[j] represents the length of the longest palindrome substring ending at index j in t
        int[] p2 = new int[m + 1];
        for (int i = 0; i < m; i++) {
            p2[i] = Math.max(p2[i], 1);
            for (int l = i, r = i; l >= 0 && r < m && t.charAt(l) == t.charAt(r); l--, r++) {
                p2[r] = Math.max(p2[r], r - l + 1);
            }
            for (int l = i, r = i + 1; l >= 0 && r < m && t.charAt(l) == t.charAt(r); l--, r++) {
                p2[r] = Math.max(p2[r], r - l + 1);
            }
        }
        
        // Base answer: The longest palindrome comes entirely from s or entirely from t
        int ans = 0;
        for (int v : p1) ans = Math.max(ans, v);
        for (int v : p2) ans = Math.max(ans, v);
        
        // 3. DP: Handle cases where the palindrome crosses the boundary
        // dp[i][j] represents the matched length using s[i] and t[j] as endpoints
        int[][] dp = new int[n + 1][m + 1];
        
        // Traverse in reverse order to ensure dp[i-1][j+1] has been computed
        for (int i = 0; i < n; i++) {
            for (int j = m - 1; j >= 0; j--) {
                if (s.charAt(i) == t.charAt(j)) {
                    // If characters match, extend the palindrome formed by inner layers
                    dp[i][j] = 2;
                    if (i > 0 && j < m - 1) {
                        dp[i][j] += dp[i - 1][j + 1];
                    }
                    
                    // The current matched palindrome can also connect to internal palindromes of s or t
                    // Try extending using the remaining part of s (starting from i+1)
                    int extendS = (i + 1 < n) ? p1[i + 1] : 0;
                    // Try extending using the remaining part of t (ending at j-1)
                    int extendT = (j - 1 >= 0) ? p2[j - 1] : 0;
                    
                    ans = Math.max(ans, dp[i][j] + Math.max(extendS, extendT));
                }
            }
        }
        
        return ans;
    }
}