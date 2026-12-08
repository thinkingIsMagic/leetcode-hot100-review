// 1. 两数之和 · 简单
// 力扣原文：https://leetcode.cn/problems/two-sum/
// 题意：在数组中选出两个不同位置，使值的和等于 target，返回这两个下标。题目保证有唯一一对，返回顺序不限。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package arrays;

import java.util.Arrays;

public class P0001 {
    public int[] twoSum(int[] nums, int target) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给定一个整数数组 nums 和一个整数目标值」…
    // 官方示例
    //   输入：nums = [2,7,11,15], target = 9
    //   输出：[0,1]

    // 本地示例的预期输出：[0, 1]
    public static void main(String[] args) {
        System.out.println(Arrays.toString(new P0001().twoSum(new int[]{2, 7, 11, 15}, 9)));
    }
}
