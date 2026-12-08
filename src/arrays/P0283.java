// 283. 移动零 · 简单
// 力扣原文：https://leetcode.cn/problems/move-zeroes/
// 题意：把数组中的零移到末尾，非零元素保持原来的相对顺序。直接修改原数组。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package arrays;

import java.util.Arrays;

public class P0283 {
    public void moveZeroes(int[] nums) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给定一个数组 nums」…
    // 官方示例
    //   输入：nums = [0,1,0,3,12]
    //   输出：[1,3,12,0,0]

    // 本地示例的预期输出：[1, 3, 12, 0, 0]
    public static void main(String[] args) {
        int[] nums = {0, 1, 0, 3, 12};
        new P0283().moveZeroes(nums);
        System.out.println(Arrays.toString(nums));
    }
}
