import java.util.ArrayList;
import java.util.List;

class Solution {
    public String sortVowels(String s) {
        int[] freq = new int[128];
        List<Character> order = new ArrayList<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (isVowel(c)) {
                if (freq[c] == 0) {
                    order.add(c);
                }
                freq[c]++;
            }
        }

        order.sort((a, b) -> Integer.compare(freq[b], freq[a]));

        char[] ans = s.toCharArray();
        int idx = 0;
        for (int i = 0; i < ans.length; i++) {
            if (!isVowel(ans[i])) {
                continue;
            }
            while (idx < order.size() && freq[order.get(idx)] == 0) {
                idx++;
            }
            char v = order.get(idx);
            ans[i] = v;
            freq[v]--;
        }

        return new String(ans);
    }

    private boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
}