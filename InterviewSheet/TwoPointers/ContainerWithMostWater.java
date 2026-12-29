/**
 * Problem: Container With Most Water (LeetCode #11)
 * Time: O(n) | Space: O(1)
 */
public class ContainerWithMostWater {
    public static int maxArea(int[] h) {
        int l = 0, r = h.length - 1, best = 0;
        while (l < r) {
            best = Math.max(best, Math.min(h[l], h[r]) * (r - l));
            if (h[l] < h[r]) l++; else r--;
        }
        return best;
    }
}
