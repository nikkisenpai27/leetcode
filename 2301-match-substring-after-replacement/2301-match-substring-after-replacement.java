class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canReplace = new boolean[128][128];
        for (char[] map : mappings) {
            canReplace[map[0]][map[1]] = true;
        }

        int n = s.length();
        int m = sub.length();
        if (m > n) {
            return false;
        }

        for (int i = 0; i <= n - m; i++) {
            boolean matched = true;
            for (int j = 0; j < m; j++) {
                char target = sub.charAt(j);
                char actual = s.charAt(i + j);
                if (target != actual && !canReplace[target][actual]) {
                    matched = false;
                    break;
                }
            }
            if (matched) {
                return true;
            }
        }

        return false;
    }
}