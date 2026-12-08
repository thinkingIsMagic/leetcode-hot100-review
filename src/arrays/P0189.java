// 189. 轮转数组 · 中等
// 力扣原文：https://leetcode.cn/problems/rotate-array/
// 题意：将数组元素循环右移 k 个位置，k 可以为零。进阶要求原地操作且只用常数额外空间。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package arrays;

import java.util.Arrays;

public class P0189 {
    public void rotate(int[] nums, int k) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给定一个整数数组 nums」…
    // 官方示例
    //   输入：nums = [1,2,3,4,5,6,7], k = 3
    //   输出：[5,6,7,1,2,3,4]

    // 本地示例的预期输出：[5, 6, 7, 1, 2, 3, 4]
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5, 6, 7};
        new P0189().rotate(nums, 3);
        System.out.println(Arrays.toString(nums));
    }
}
