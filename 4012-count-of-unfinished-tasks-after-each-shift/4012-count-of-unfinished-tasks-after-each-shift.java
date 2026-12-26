class Solution {
    public int[] countTasks(int[] tasks, int[] shifts) {
        int n = tasks.length;
        int m = shifts.length;

        long[] pref = new long[n + 1];
        for (int i = 0; i < n; i++) {
            pref[i + 1] = pref[i] + tasks[i];
        }

        int[] ans = new int[m];
        int idx = 0;     // current task index in the cycle
        long done = 0;   // work already completed on tasks[idx]

        for (int j = 0; j < m; j++) {
            long target = pref[idx] + done + shifts[j];

            if (target >= pref[n]) {
                ans[j] = 0;
                idx = 0;
                done = 0;
            } else {
                // First index k in [idx + 1, n] such that pref[k] > target
                int lo = idx + 1;
                int hi = n;
                while (lo < hi) {
                    int mid = lo + (hi - lo) / 2;
                    if (pref[mid] <= target) {
                        lo = mid + 1;
                    } else {
                        hi = mid;
                    }
                }
                int currentTask = lo - 1;
                done = target - pref[currentTask];
                idx = currentTask;
                ans[j] = n - currentTask;
            }
        }

        return ans;
    }
}