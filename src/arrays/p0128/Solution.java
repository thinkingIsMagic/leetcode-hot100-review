package arrays.p0128;

import java.util.HashSet;
import java.util.Set;

/** 128. 最长连续序列 */
public class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> values = new HashSet<>();
        for (int num : nums) {
            values.add(num);
        }
        int best = 0;
        for (int start : values) {
            if (start != Integer.MIN_VALUE && values.contains(start - 1)) {
                continue;
            }
            int end = start;
            while (end != Integer.MAX_VALUE && values.contains(end + 1)) {
                end++;
            }
            best = Math.max(best, end - start + 1);
        }
        return best;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().longestConsecutive(new int[]{100, 4, 200, 1, 3, 2, 2}));
    }
}
