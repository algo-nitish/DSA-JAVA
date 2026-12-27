/**
 * Problem: Contains Duplicate (LeetCode #217)
 * Time: O(n) | Space: O(n)
 */
import java.util.*;
public class ContainsDuplicate {
    public static boolean containsDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int n : nums) if (!set.add(n)) return true;
        return false;
    }
}
