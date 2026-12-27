class Solution {
    public int nearestDrone(int[][] drones, int[] target) {
        int bestIdx = -1;
        int bestDist = Integer.MAX_VALUE;
        int tx = target[0];
        int ty = target[1];

        for (int i = 0; i < drones.length; i++) {
            int x = drones[i][0];
            int y = drones[i][1];
            int range = drones[i][2];

            int dist = Math.abs(x - tx) + Math.abs(y - ty);
            if (dist <= range && dist < bestDist) {
                bestDist = dist;
                bestIdx = i;
            }
        }

        return bestIdx;
    }
}