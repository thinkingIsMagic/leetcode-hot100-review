// 15. 三数之和 · 中等
// 力扣原文：https://leetcode.cn/problems/3sum/
// 题意：找到三个互异下标，使对应的值之和为零。返回所有不重复的值三元组。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package arrays;

import java.util.List;

public class P0015 {
    public List<List<Integer>> threeSum(int[] nums) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给你一个整数数组 nums」…
    // 官方示例
    //   输入：nums = [-1,0,1,2,-1,-4]
    //   输出：[[-1,-1,2],[-1,0,1]]

    // 本地示例的预期输出：[[-1, -1, 2], [-1, 0, 1]]
    public static void main(String[] args) {
        System.out.println(new P0015().threeSum(new int[]{-1, 0, 1, 2, -1, -4}));
    }
}
