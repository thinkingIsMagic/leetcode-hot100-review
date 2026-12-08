// 64. 最小路径和 · 中等
// 力扣原文：https://leetcode.cn/problems/minimum-path-sum/
// 题意：只能向右或向下走，从网格左上角到右下角。返回沿路经过格子的最小数值总和。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package dp;

public class P0064 {
    public int minPathSum(int[][] grid) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给定一个包含非负整数的 m x n 网格」…
    // 官方示例
    //   输入：grid = [[1,3,1],[1,5,1],[4,2,1]]
    //   输出：7

    // 本地示例的预期输出：7
    public static void main(String[] args) {
        System.out.println(new P0064().minPathSum(new int[][]{{1, 3, 1}, {1, 5, 1}, {4, 2, 1}}));
    }
}
