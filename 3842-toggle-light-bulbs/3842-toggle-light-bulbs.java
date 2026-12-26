class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] state = new int[101]; // 1..100, 0 = off, 1 = on
        
        for (int b : bulbs) {
            state[b] ^= 1; // toggle: 0→1, 1→0
        }
        
        List<Integer> ans = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (state[i] == 1) {
                ans.add(i);
            }
        }
        return ans;
    }
}