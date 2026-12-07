import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

class Solution {
    private static final double INF = 1e18;

    public double minTime(int n, int k, int m, int[] time, double[] mul) {
        // Edge case: If boat capacity is 1 and multiple people exist, 
        // someone must always return, making it impossible to finish.
        if (k == 1 && n > 1) {
            return -1.0;
        }

        int fullMask = (1 << n) - 1;
        int maxMask = fullMask + 1;

        // Precompute the maximum time for any subset (used for crossing time)
        int[] maxTimeSubset = new int[maxMask];
        for (int mask = 1; mask <= fullMask; mask++) {
            int lsb = Integer.numberOfTrailingZeros(mask);
            maxTimeSubset[mask] = Math.max(maxTimeSubset[mask ^ (1 << lsb)], time[lsb]);
        }

        // dist[mask][stage][side] = min time to reach this state
        // side: 0 = boat at base, 1 = boat at destination
        double[][][] dist = new double[maxMask][m][2];
        for (int i = 0; i < maxMask; i++) {
            for (int j = 0; j < m; j++) {
                Arrays.fill(dist[i][j], INF);
            }
        }

        PriorityQueue<double[]> pq = new PriorityQueue<>(Comparator.comparingDouble(a -> a[0]));
        
        // Start: no one at destination (mask=0), stage 0, boat at base (side=0)
        dist[0][0][0] = 0.0;
        pq.offer(new double[]{0.0, 0, 0, 0}); // {time, mask, stage, side}

        while (!pq.isEmpty()) {
            double[] cur = pq.poll();
            double currentTime = cur[0];
            int mask = (int) cur[1];
            int stage = (int) cur[2];
            int side = (int) cur[3];

            if (currentTime > dist[mask][stage][side]) {
                continue;
            }

            // Goal reached: everyone at destination and boat is there
            if (mask == fullMask && side == 1) {
                return currentTime;
            }

            if (side == 0) {
                // Boat is at base: choose a group to send to destination
                int remaining = fullMask ^ mask; // People still at base
                
                // Enumerate non-empty submasks of remaining
                for (int sub = remaining; sub > 0; sub = (sub - 1) & remaining) {
                    if (Integer.bitCount(sub) > k) {
                        continue;
                    }
                    
                    double tripTime = maxTimeSubset[sub] * mul[stage];
                    double nextTime = currentTime + tripTime;
                    int nextStage = (stage + ((int) Math.floor(tripTime) % m)) % m;
                    int nextMask = mask | sub;

                    if (nextTime < dist[nextMask][nextStage][1]) {
                        dist[nextMask][nextStage][1] = nextTime;
                        pq.offer(new double[]{nextTime, nextMask, nextStage, 1});
                    }
                }
            } else {
                // Boat is at destination: send someone back to base
                // (Only if there are people still at base)
                int peopleAtDest = mask;
                if (peopleAtDest == 0) continue; // Should not happen if side=1, but safety check

                // Iterate through set bits (people at destination)
                for (int i = peopleAtDest; i > 0; i &= i - 1) {
                    int lsb = Integer.numberOfTrailingZeros(i);
                    double returnTime = time[lsb] * mul[stage];
                    double nextTime = currentTime + returnTime;
                    int nextStage = (stage + ((int) Math.floor(returnTime) % m)) % m;
                    int nextMask = mask ^ (1 << lsb);

                    if (nextTime < dist[nextMask][nextStage][0]) {
                        dist[nextMask][nextStage][0] = nextTime;
                        pq.offer(new double[]{nextTime, nextMask, nextStage, 0});
                    }
                }
            }
        }

        return -1.0;
    }
}