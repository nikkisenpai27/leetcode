class Solution {
    public long subArrayRanges(int[] nums) {
        return sumSubarrayMax(nums) - sumSubarrayMin(nums);
    }

    // Sum of maximums of all subarrays
    private long sumSubarrayMax(int[] nums) {
        int n = nums.length;
        long sum = 0;
        int[] prevGreater = new int[n]; // previous strictly greater
        int[] nextGreater = new int[n]; // next greater or equal
        Deque<Integer> stack = new ArrayDeque<>();

        // Previous strictly greater
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] <= nums[i]) stack.pop();
            prevGreater[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        stack.clear();
        // Next greater or equal
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && nums[stack.peek()] < nums[i]) stack.pop();
            nextGreater[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }

        for (int i = 0; i < n; i++) {
            long left = i - prevGreater[i];
            long right = nextGreater[i] - i;
            sum += left * right * nums[i];
        }
        return sum;
    }

    // Sum of minimums of all subarrays
    private long sumSubarrayMin(int[] nums) {
        int n = nums.length;
        long sum = 0;
        int[] prevSmaller = new int[n]; // previous strictly smaller
        int[] nextSmaller = new int[n]; // next smaller or equal
        Deque<Integer> stack = new ArrayDeque<>();

        // Previous strictly smaller
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] >= nums[i]) stack.pop();
            prevSmaller[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        stack.clear();
        // Next smaller or equal
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && nums[stack.peek()] > nums[i]) stack.pop();
            nextSmaller[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }

        for (int i = 0; i < n; i++) {
            long left = i - prevSmaller[i];
            long right = nextSmaller[i] - i;
            sum += left * right * nums[i];
        }
        return sum;
    }
}