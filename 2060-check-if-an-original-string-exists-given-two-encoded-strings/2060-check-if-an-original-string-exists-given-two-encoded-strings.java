class Solution {
    private String s1, s2;
    private Map<String, Boolean> memo;
    
    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.memo = new HashMap<>();
        return dfs(0, 0, 0);
    }
    
    private boolean dfs(int i, int j, int diff) {
        // If both strings are exhausted
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }
        
        String key = i + "," + j + "," + diff;
        if (memo.containsKey(key)) {
            return memo.get(key);
        }
        
        boolean result = false;
        
        if (diff > 0) {
            // s1 is ahead, need to consume from s2
            if (j < s2.length()) {
                if (Character.isDigit(s2.charAt(j))) {
                    // Parse number from s2
                    int num = 0;
                    for (int k = j; k < s2.length() && Character.isDigit(s2.charAt(k)) && k < j + 3; k++) {
                        num = num * 10 + (s2.charAt(k) - '0');
                        if (dfs(i, k + 1, diff - num)) {
                            result = true;
                            break;
                        }
                    }
                } else {
                    // Consume single letter from s2
                    result = dfs(i, j + 1, diff - 1);
                }
            }
        } else if (diff < 0) {
            // s2 is ahead, need to consume from s1
            if (i < s1.length()) {
                if (Character.isDigit(s1.charAt(i))) {
                    // Parse number from s1
                    int num = 0;
                    for (int k = i; k < s1.length() && Character.isDigit(s1.charAt(k)) && k < i + 3; k++) {
                        num = num * 10 + (s1.charAt(k) - '0');
                        if (dfs(k + 1, j, diff + num)) {
                            result = true;
                            break;
                        }
                    }
                } else {
                    // Consume single letter from s1
                    result = dfs(i + 1, j, diff + 1);
                }
            }
        } else {
            // diff == 0: both are at same position
            if (i < s1.length() && j < s2.length()) {
                char c1 = s1.charAt(i);
                char c2 = s2.charAt(j);
                
                if (Character.isDigit(c1) && Character.isDigit(c2)) {
                    // Number vs Number: parse both and try all combinations
                    int num1 = 0;
                    for (int k1 = i; k1 < s1.length() && Character.isDigit(s1.charAt(k1)) && k1 < i + 3; k1++) {
                        num1 = num1 * 10 + (s1.charAt(k1) - '0');
                        int num2 = 0;
                        for (int k2 = j; k2 < s2.length() && Character.isDigit(s2.charAt(k2)) && k2 < j + 3; k2++) {
                            num2 = num2 * 10 + (s2.charAt(k2) - '0');
                            if (dfs(k1 + 1, k2 + 1, num1 - num2)) {
                                result = true;
                                break;
                            }
                        }
                        if (result) break;
                    }
                } else if (Character.isDigit(c1)) {
                    // Number vs Letter: consume from s1's number
                    int num1 = 0;
                    for (int k1 = i; k1 < s1.length() && Character.isDigit(s1.charAt(k1)) && k1 < i + 3; k1++) {
                        num1 = num1 * 10 + (s1.charAt(k1) - '0');
                        if (dfs(k1 + 1, j + 1, num1 - 1)) {
                            result = true;
                            break;
                        }
                    }
                } else if (Character.isDigit(c2)) {
                    // Letter vs Number: consume from s2's number
                    int num2 = 0;
                    for (int k2 = j; k2 < s2.length() && Character.isDigit(s2.charAt(k2)) && k2 < j + 3; k2++) {
                        num2 = num2 * 10 + (s2.charAt(k2) - '0');
                        if (dfs(i + 1, k2 + 1, 1 - num2)) {
                            result = true;
                            break;
                        }
                    }
                } else {
                    // Letter vs Letter: must match
                    if (c1 == c2) {
                        result = dfs(i + 1, j + 1, 0);
                    }
                }
            }
        }
        
        memo.put(key, result);
        return result;
    }
}