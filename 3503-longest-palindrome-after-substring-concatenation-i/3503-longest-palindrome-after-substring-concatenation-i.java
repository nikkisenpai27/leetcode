class Solution {
    public int longestPalindrome(String s, String t) {
        int maxLen = 0;
        // Case 1: Palindrome entirely within s
        maxLen = Math.max(maxLen, longestPalindromicSubstring(s));
        // Case 2: Palindrome entirely within t
        maxLen = Math.max(maxLen, longestPalindromicSubstring(t));

        int sLen = s.length();
        int tLen = t.length();

        // Case 3: Palindrome spans across s and t
        for (int i = 0; i < sLen; i++) {
            for (int j = i; j < sLen; j++) {
                int m = j - i + 1; // length of substring from s
                for (int k = 0; k < tLen; k++) {
                    for (int l = k; l < tLen; l++) {
                        int n = l - k + 1; // length of substring from t
                        int totalLength = m + n;
                        if (totalLength <= maxLen) continue;

                        boolean isPalindrome = true;
                        for (int p = 0; p < totalLength / 2; p++) {
                            int q = totalLength - 1 - p;
                            char c1 = (p < m) ? s.charAt(i + p) : t.charAt(k + (p - m));
                            char c2 = (q < m) ? s.charAt(i + q) : t.charAt(k + (q - m));
                            if (c1 != c2) {
                                isPalindrome = false;
                                break;
                            }
                        }
                        if (isPalindrome) {
                            maxLen = totalLength;
                        }
                    }
                }
            }
        }
        return maxLen;
    }

    private int longestPalindromicSubstring(String str) {
        int max = 0;
        int len = str.length();
        for (int i = 0; i < len; i++) {
            for (int j = i; j < len; j++) {
                boolean isPalin = true;
                int left = i, right = j;
                while (left < right) {
                    if (str.charAt(left) != str.charAt(right)) {
                        isPalin = false;
                        break;
                    }
                    left++;
                    right--;
                }
                if (isPalin) {
                    max = Math.max(max, j - i + 1);
                }
            }
        }
        return max;
    }
}