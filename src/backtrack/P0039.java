// 39. 组合总和 · 中等
// 力扣原文：https://leetcode.cn/problems/combination-sum/
// 题意：从互异正整数候选中选数，使总和等于 target。候选可重复使用，返回不重复的组合。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package backtrack;

import java.util.List;

public class P0039 {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给你一个 无重复元素 的整数数组」…
    // 官方示例
    //   输入：candidates = [2,3,6,7], target = 7
    //   输出：[[2,2,3],[7]]

    // 本地示例的预期输出：[[2, 2, 3], [7]]
    public static void main(String[] args) {
        System.out.println(new P0039().combinationSum(new int[]{2, 3, 6, 7}, 7));
    }
}
