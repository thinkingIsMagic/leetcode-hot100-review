// 994. 腐烂的橘子 · 中等
// 力扣原文：https://leetcode.cn/problems/rotting-oranges/
// 题意：腐烂橘子每分钟会使四邻的新鲜橘子腐烂。返回全部变腐烂的最少分钟数，无法完成时返回 −1。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package graph;

public class P0994 {
    public int orangesRotting(int[][] grid) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「在给定的 m x n 网格 grid 中」…
    // 官方示例
    //   输入：grid = [[2,1,1],[1,1,0],[0,1,1]]
    //   输出：4

    // 本地示例的预期输出：4
    public static void main(String[] args) {
        System.out.println(new P0994().orangesRotting(new int[][]{{2, 1, 1}, {1, 1, 0}, {0, 1, 1}}));
    }
}
