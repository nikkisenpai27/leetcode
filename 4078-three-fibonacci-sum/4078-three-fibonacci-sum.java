class Solution {
    private static final Set<Integer> fibSet = new HashSet<>();
    
    static {
        int a = 0, b = 1;
        while (b < 1_000_000_001) {
            int c = a + b;
            a = b;
            b = c;
            fibSet.add(b);
        }
    }
    
    public boolean threeFibonacciSum(int n) {
        return n % 2 == 0 && fibSet.contains(n / 2);
    }
}