package binary.p0034;

import java.util.Arrays;

/** 34. 在排序数组中查找元素的第一个和最后一个位置 */
public class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = boundary(nums, target, false);
        if (first == nums.length || nums[first] != target) {
            return new int[]{-1, -1};
        }
        return new int[]{first, boundary(nums, target, true) - 1};
    }

    private int boundary(int[] nums, int target, boolean upper) {
        int left = 0;
        int right = nums.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < target || (upper && nums[mid] == target)) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(Arrays.toString(new Solution().searchRange(new int[]{5, 7, 7, 8, 8, 10}, 8)));
    }
}
