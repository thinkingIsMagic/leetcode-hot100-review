package arrays.p0031;

import java.util.Arrays;

/** 31. 下一个排列 */
public class Solution {
    public void nextPermutation(int[] nums) {
        int pivot = nums.length - 2;
        while (pivot >= 0 && nums[pivot] >= nums[pivot + 1]) {
            pivot--;
        }
        if (pivot >= 0) {
            int successor = nums.length - 1;
            while (nums[successor] <= nums[pivot]) {
                successor--;
            }
            swap(nums, pivot, successor);
        }
        for (int left = pivot + 1, right = nums.length - 1; left < right; left++, right--) {
            swap(nums, left, right);
        }
    }

    private void swap(int[] nums, int a, int b) {
        int value = nums[a];
        nums[a] = nums[b];
        nums[b] = value;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        int[] nums = {1, 3, 2};
        new Solution().nextPermutation(nums);
        System.out.println(Arrays.toString(nums));
    }
}
