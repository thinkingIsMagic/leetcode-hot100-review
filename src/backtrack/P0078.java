// 78. 子集 · 中等
// 力扣原文：https://leetcode.cn/problems/subsets/
// 题意：枚举互异整数数组的所有子集，包含空集，不能有重复结果。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package backtrack;

import java.util.List;

public class P0078 {
    public List<List<Integer>> subsets(int[] nums) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给你一个整数数组 nums」…
    // 官方示例
    //   输入：nums = [1,2,3]
    //   输出：[[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]

    // 本地示例的预期输出：[[], [1], [1, 2], [2]]
    public static void main(String[] args) {
        System.out.println(new P0078().subsets(new int[]{1, 2}));
    }
}
