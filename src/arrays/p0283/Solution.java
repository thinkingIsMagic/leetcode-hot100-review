package arrays.p0283;

import java.util.Arrays;

/** 283. 移动零 */
public class Solution {
    public void moveZeroes(int[] nums) {
        int write = 0;
        for (int num : nums) {
            if (num != 0) {
                nums[write++] = num;
            }
        }
        Arrays.fill(nums, write, nums.length, 0);
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        int[] nums = {0, 1, 0, 3, 12};
        new Solution().moveZeroes(nums);
        System.out.println(Arrays.toString(nums));
    }
}
