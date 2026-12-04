class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        // Iterate through the first half (including the middle character for odd lengths)
        for (int i = 0; i < n / 2 + 1; ++i) {
            // Check if the character at the current index matches its symmetric counterpart
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }
        return -1;
    }
}