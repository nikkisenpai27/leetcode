import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<String>> wordSquares(String[] words) {
        // Sort first to ensure the final output is in lexicographical order
        Arrays.sort(words);
        int n = words.length;
        List<List<String>> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String top = words[i];
            for (int j = 0; j < n; j++) {
                if (j == i) continue;
                String left = words[j];
                // Top-left corner constraint
                if (top.charAt(0) != left.charAt(0)) continue;

                for (int k = 0; k < n; k++) {
                    if (k == i || k == j) continue;
                    String right = words[k];
                    // Top-right corner constraint
                    if (top.charAt(3) != right.charAt(0)) continue;

                    for (int h = 0; h < n; h++) {
                        if (h == i || h == j || h == k) continue;
                        String bottom = words[h];
                        // Bottom-left and bottom-right corner constraints
                        if (bottom.charAt(0) == left.charAt(3)
                                && bottom.charAt(3) == right.charAt(3)) {
                            ans.add(Arrays.asList(top, left, right, bottom));
                        }
                    }
                }
            }
        }
        return ans;
    }
}