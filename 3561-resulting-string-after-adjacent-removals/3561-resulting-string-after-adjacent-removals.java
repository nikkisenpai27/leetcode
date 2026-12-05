class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();
        
        for (char c : s.toCharArray()) {
            if (stack.length() > 0 && isConsecutive(stack.charAt(stack.length() - 1), c)) {
                // Remove the pair (pop from stack)
                stack.deleteCharAt(stack.length() - 1);
            } else {
                // Keep the character (push to stack)
                stack.append(c);
            }
        }
        
        return stack.toString();
    }
    
    private boolean isConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        // Consecutive if difference is 1 (e.g., 'a' & 'b') or 25 (e.g., 'a' & 'z')
        return diff == 1 || diff == 25;
    }
}