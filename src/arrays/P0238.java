// 238. 除了自身以外数组的乘积 · 中等
// 力扣原文：https://leetcode.cn/problems/product-of-array-except-self/
// 题意：构造答案数组，其中第 i 项是输入中除下标 i 之外所有元素的乘积。要求线性时间且禁用除法。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package arrays;

import java.util.Arrays;

public class P0238 {
    public int[] productExceptSelf(int[] nums) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给你一个整数数组 nums」…
    // 官方示例
    //   输入：nums = [1,2,3,4]
    //   输出：[24,12,8,6]

    // 本地示例的预期输出：[0, 0, 9, 0, 0]
    public static void main(String[] args) {
        System.out.println(Arrays.toString(new P0238().productExceptSelf(new int[]{-1, 1, 0, -3, 3})));
    }
}
