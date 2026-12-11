class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length(), n = t.length();
        int i0 = 0; // Progress without using replacement
        int i1 = 0; // Progress with at most one replacement available
        int j = 0;  // Pointer for t

        while (i1 < m && j < n) {
            // Try to match s[i1] with t[j] (using replacement if needed)
            if (s.charAt(i1) == t.charAt(j)) {
                i1++;
            }
            // Reserve one character position for the replacement
            i1 = Math.max(i1, i0 + 1);
            
            // Try to match s[i0] with t[j] (without using replacement)
            if (s.charAt(i0) == t.charAt(j)) {
                i0++;
            }
            j++;
        }
        // If i1 reaches the end of s, it means we succeeded
        return i1 == m;
    }
}