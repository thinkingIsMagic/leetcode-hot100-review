package arrays.p0075;

import java.util.Arrays;

/** 75. 颜色分类 */
public class Solution {
    public void sortColors(int[] nums) {
        int zero = 0;
        int i = 0;
        int two = nums.length - 1;
        while (i <= two) {
            if (nums[i] == 0) {
                swap(nums, zero++, i++);
            } else if (nums[i] == 2) {
                swap(nums, i, two--);
            } else {
                i++;
            }
        }
    }

    private void swap(int[] nums, int a, int b) {
        int value = nums[a];
        nums[a] = nums[b];
        nums[b] = value;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        int[] nums = {2, 0, 2, 1, 1, 0};
        new Solution().sortColors(nums);
        System.out.println(Arrays.toString(nums));
    }
}
