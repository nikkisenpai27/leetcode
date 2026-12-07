class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int count = 0;
        
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 'H') {
                // If already fed by a bucket on the left, skip
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }
                // Prefer placing a bucket on the right
                if (i + 1 < arr.length && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    count++;
                } 
                // Otherwise try the left
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    count++;
                } 
                // No valid placement
                else {
                    return -1;
                }
            }
        }
        return count;
    }
}