import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int primeSubarray(int[] nums, int k) {
        int n = nums.length;
        int maxVal = 0;
        for (int v : nums) maxVal = Math.max(maxVal, v);

        boolean[] isPrime = new boolean[maxVal + 1];
        if (maxVal >= 2) {
            for (int i = 2; i <= maxVal; i++) isPrime[i] = true;
            for (int i = 2; (long) i * i <= maxVal; i++) {
                if (isPrime[i]) {
                    for (int j = i * i; j <= maxVal; j += i) {
                        isPrime[j] = false;
                    }
                }
            }
        }

        Deque<Integer> maxQ = new ArrayDeque<>();
        Deque<Integer> minQ = new ArrayDeque<>();
        Deque<Integer> primeQ = new ArrayDeque<>(); // indices of primes in window

        int left = 0;
        long ans = 0;

        for (int right = 0; right < n; right++) {
            int val = nums[right];
            if (val <= maxVal && isPrime[val]) {
                while (!maxQ.isEmpty() && nums[maxQ.peekLast()] <= val) maxQ.pollLast();
                maxQ.addLast(right);
                while (!minQ.isEmpty() && nums[minQ.peekLast()] >= val) minQ.pollLast();
                minQ.addLast(right);
                primeQ.addLast(right);
            }

            // Shrink window while prime gap > k
            while (!maxQ.isEmpty() && !minQ.isEmpty()
                    && nums[maxQ.peekFirst()] - nums[minQ.peekFirst()] > k) {
                if (maxQ.peekFirst() == left) maxQ.pollFirst();
                if (minQ.peekFirst() == left) minQ.pollFirst();
                if (!primeQ.isEmpty() && primeQ.peekFirst() == left) primeQ.pollFirst();
                left++;
            }

            // If at least two primes in window, count valid left endpoints
            if (primeQ.size() >= 2) {
                // The second-to-last prime index in the deque
                // We can get it by removing the last element temporarily
                int lastPrime = primeQ.pollLast();
                int secondLastPrime = primeQ.peekLast();
                primeQ.addLast(lastPrime); // restore

                // Valid left endpoints: from 'left' to 'secondLastPrime'
                ans += (secondLastPrime - left + 1);
            }
        }
        return (int) ans;
    }
}