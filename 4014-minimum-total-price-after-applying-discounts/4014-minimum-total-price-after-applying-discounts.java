import java.util.Arrays;

class Solution {
    public double minPrice(int[] prices, int[] discounts) {
        Arrays.sort(prices);
        Arrays.sort(discounts);

        int i = prices.length - 1;
        int j = discounts.length - 1;
        double total = 0.0;

        while (i >= 0 && j >= 0) {
            int keep = Math.max(0, 100 - discounts[j]);
            total += prices[i] * keep / 100.0;
            i--;
            j--;
        }

        while (i >= 0) {
            total += prices[i];
            i--;
        }

        return total;
    }
}