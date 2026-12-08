// 46. 全排列 · 中等
// 力扣原文：https://leetcode.cn/problems/permutations/
// 题意：枚举互异整数数组的所有排列，结果顺序不限。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package backtrack;

import java.util.List;

public class P0046 {
    public List<List<Integer>> permute(int[] nums) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给定一个不含重复数字的数组 nums」…
    // 官方示例
    //   输入：nums = [1,2,3]
    //   输出：[[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]

    // 本地示例的预期输出：[[1, 2, 3], [1, 3, 2], [2, 1, 3], [2, 3, 1], [3, 1, 2], [3, 2, 1]]
    public static void main(String[] args) {
        System.out.println(new P0046().permute(new int[]{1, 2, 3}));
    }
}
