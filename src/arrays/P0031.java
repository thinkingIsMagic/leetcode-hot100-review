// 31. 下一个排列 · 中等
// 力扣原文：https://leetcode.cn/problems/next-permutation/
// 题意：原地得到字典序上紧接当前排列的下一种排列。当前已经最大时回到最小排列。只用常数额外空间。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package arrays;

import java.util.Arrays;

public class P0031 {
    public void nextPermutation(int[] nums) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「整数数组的一个 排列 就是将其所有成员以序列」…
    // 官方示例
    //   输入：nums = [1,2,3]
    //   输出：[1,3,2]

    // 本地示例的预期输出：[2, 1, 3]
    public static void main(String[] args) {
        int[] nums = {1, 3, 2};
        new P0031().nextPermutation(nums);
        System.out.println(Arrays.toString(nums));
    }
}
