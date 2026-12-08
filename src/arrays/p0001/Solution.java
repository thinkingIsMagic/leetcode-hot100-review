package arrays.p0001;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/** 1. 两数之和 */
public class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            Integer other = seen.get(target - nums[i]);
            if (other != null) {
                return new int[]{other, i};
            }
            seen.put(nums[i], i);
        }
        return new int[0];
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(Arrays.toString(new Solution().twoSum(new int[]{2, 7, 11, 15}, 9)));
    }
}
