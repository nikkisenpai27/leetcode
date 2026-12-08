import java.util.*;

class Solution {
    public int countTrapezoids(int[][] points) {
        int n = points.length;
        // slope -> (lineKey -> count of segments)
        Map<Double, Map<Double, Integer>> bySlope = new HashMap<>(n * n);
        // midpointKey -> (slope -> count of segments)
        Map<Integer, Map<Double, Integer>> byMidpoint = new HashMap<>(n * n);

        for (int i = 0; i < n; i++) {
            int x1 = points[i][0], y1 = points[i][1];
            for (int j = 0; j < i; j++) {
                int x2 = points[j][0], y2 = points[j][1];
                int dx = x2 - x1;
                int dy = y2 - y1;

                double slope;
                double lineKey;
                if (dx == 0) {
                    slope = Double.MAX_VALUE;
                    lineKey = x1;
                } else {
                    slope = (double) dy / dx;
                    // Line equation: y = m*x + b => b = (y1*dx - x1*dy) / dx
                    lineKey = (double) ((long) y1 * dx - (long) x1 * dy) / dx;
                }

                if (slope == -0.0) slope = 0.0;
                if (lineKey == -0.0) lineKey = 0.0;

                bySlope
                    .computeIfAbsent(slope, k -> new HashMap<>())
                    .merge(lineKey, 1, Integer::sum);

                // Coordinates are in [-1000, 1000], so sums are in [-2000, 2000]
                int midKey = (x1 + x2 + 2000) * 4001 + (y1 + y2 + 2000);
                byMidpoint
                    .computeIfAbsent(midKey, k -> new HashMap<>())
                    .merge(slope, 1, Integer::sum);
            }
        }

        int ans = 0;

        // Count pairs of parallel segments on distinct lines for each slope
        for (Map<Double, Integer> lines : bySlope.values()) {
            int prefixSum = 0;
            for (int count : lines.values()) {
                ans += prefixSum * count;
                prefixSum += count;
            }
        }

        // Subtract parallelograms (pairs of segments sharing a midpoint with different slopes)
        for (Map<Double, Integer> slopes : byMidpoint.values()) {
            int prefixSum = 0;
            for (int count : slopes.values()) {
                ans -= prefixSum * count;
                prefixSum += count;
            }
        }

        return ans;
    }
}