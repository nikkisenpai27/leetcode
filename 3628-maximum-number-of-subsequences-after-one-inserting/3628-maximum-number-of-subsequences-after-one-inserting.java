class Solution {
    public long numOfSubsequences(String s) {
        int n = s.length();
        char[] arr = s.toCharArray();
        
        // Count total T's
        long totalT = 0;
        for (char c : arr) {
            if (c == 'T') totalT++;
        }
        
        long countL = 0;      // L's seen so far
        long countC = 0;      // C's seen so far
        long countLC = 0;     // "LC" subsequences seen so far
        long countCT = 0;     // "CT" subsequences seen so far
        long countLCT = 0;    // "LCT" subsequences in original string
        long maxLT = 0;       // max (L before) * (T after) for inserting 'C'
        long seenT = 0;       // T's processed so far
        
        for (char c : arr) {
            long remainingT = totalT - seenT;
            // Candidate for inserting 'C' at this position
            maxLT = Math.max(maxLT, countL * remainingT);
            
            if (c == 'L') {
                countL++;
            } else if (c == 'C') {
                countC++;
                countLC += countL;
            } else if (c == 'T') {
                countLCT += countLC;
                countCT += countC;
                seenT++;
            }
        }
        
        // Final candidate after the loop (insert C at the end)
        maxLT = Math.max(maxLT, countL * (totalT - seenT));
        
        // Maximum gain from inserting one character
        long maxGain = Math.max(maxLT, Math.max(countLC, countCT));
        
        return countLCT + maxGain;
    }
}