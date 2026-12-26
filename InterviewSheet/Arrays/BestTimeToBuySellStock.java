/**
 * Problem: Best Time to Buy and Sell Stock (LeetCode #121)
 * Time: O(n) | Space: O(1)
 */
public class BestTimeToBuySellStock {
    public static int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE, best = 0;
        for (int p : prices) {
            minPrice = Math.min(minPrice, p);
            best = Math.max(best, p - minPrice);
        }
        return best;
    }
}
