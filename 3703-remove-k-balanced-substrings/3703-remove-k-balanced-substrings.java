class Solution {
    public String removeSubstring(String s, int k) {
        // Stack stores [character, consecutive count]
        List<int[]> stack = new ArrayList<>();
        
        for (char ch : s.toCharArray()) {
            // Merge with top run if same character
            if (!stack.isEmpty() && stack.get(stack.size() - 1)[0] == ch) {
                stack.get(stack.size() - 1)[1]++;
            } else {
                stack.add(new int[]{ch, 1});
            }
            
            // Check if top forms a k-balanced block with the run below
            int n = stack.size();
            if (n >= 2 
                && stack.get(n - 1)[0] == ')' 
                && stack.get(n - 1)[1] == k 
                && stack.get(n - 2)[0] == '(' 
                && stack.get(n - 2)[1] >= k) {
                
                // Remove the ')' run entirely
                stack.remove(n - 1);
                // Consume k '(' from the run below
                stack.get(stack.size() - 1)[1] -= k;
                // Remove the '(' run if exhausted
                if (stack.get(stack.size() - 1)[1] == 0) {
                    stack.remove(stack.size() - 1);
                }
            }
        }
        
        // Reconstruct the result string
        StringBuilder result = new StringBuilder();
        for (int[] pair : stack) {
            char c = (char) pair[0];
            int count = pair[1];
            for (int i = 0; i < count; i++) {
                result.append(c);
            }
        }
        return result.toString();
    }
}