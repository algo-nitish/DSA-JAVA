/**
 * Problem: Maximum Subarray (LeetCode #53)
 * Time: O(n) | Space: O(1)
 */
public class MaximumSubarray {
    public static int maxSubArray(int[] nums) {
        int cur = nums[0], best = nums[0];
        for (int i = 1; i < nums.length; i++) {
            cur = Math.max(nums[i], cur + nums[i]);
            best = Math.max(best, cur);
        }
        return best;
    }
}
