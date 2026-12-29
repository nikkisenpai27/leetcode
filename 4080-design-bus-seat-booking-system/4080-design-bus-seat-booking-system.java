class BusBooking {
    // cost[row][col]: 0 means free, otherwise the cost recorded at booking time
    private int[][] cost;
    private int totalTime;
    private int occupiedCount;

    public BusBooking(int n) {
        cost = new int[n][4];
        totalTime = 0;
        occupiedCount = 0;
    }

    public void toggle(String seat) {
        int col = seat.charAt(0) - 'A';       // A=0, B=1, C=2, D=3
        int row = Integer.parseInt(seat.substring(1)) - 1;

        if (cost[row][col] > 0) {
            // Already booked → release
            totalTime -= cost[row][col];
            cost[row][col] = 0;
            occupiedCount--;
            return;
        }

        // Book
        int c = 1;
        // Window seat A (col=0), adjacent middle is B (col=1)
        if (col == 0 && cost[row][1] > 0) {
            c = 3;
        }
        // Window seat D (col=3), adjacent middle is C (col=2)
        if (col == 3 && cost[row][2] > 0) {
            c = 3;
        }

        cost[row][col] = c;
        totalTime += c;
        occupiedCount++;
    }

    public int getTotalTime() {
        return totalTime;
    }

    public int getMinTime() {
        return occupiedCount;
    }
}