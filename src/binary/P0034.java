// 34. 在排序数组中查找元素的第一个和最后一个位置 · 中等
// 力扣原文：https://leetcode.cn/problems/find-first-and-last-position-of-element-in-sorted-array/
// 题意：返回目标值在非降序数组中的首末下标。找不到时返回 [-1,-1]，要求对数时间。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package binary;

import java.util.Arrays;

public class P0034 {
    public int[] searchRange(int[] nums, int target) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给你一个按照非递减顺序排列的整数数组」…
    // 官方示例
    //   输入：nums = [5,7,7,8,8,10], target = 8
    //   输出：[3,4]

    // 本地示例的预期输出：[3, 4]
    public static void main(String[] args) {
        System.out.println(Arrays.toString(new P0034().searchRange(new int[]{5, 7, 7, 8, 8, 10}, 8)));
    }
}
