class Solution {
    public String largestEven(String s) {
        int i = s.length();
        // 从末尾开始，移除所有连续的 '1'
        while (i > 0 && s.charAt(i - 1) == '1') {
            i--;
        }
        return s.substring(0, i);
    }
}