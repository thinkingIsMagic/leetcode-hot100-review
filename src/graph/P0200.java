// 200. 岛屿数量 · 中等
// 力扣原文：https://leetcode.cn/problems/number-of-islands/
// 题意：用上下左右连通定义岛屿，统计字符网格中由陆地组成的岛屿个数。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package graph;

public class P0200 {
    public int numIslands(char[][] grid) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给你一个由 '1'（陆地）和 '0'（水）组」…
    // 官方示例
    //   输入：grid = [
    //         ['1','1','1','1','0'],
    //         ['1','1','0','1','0'],
    //         ['1','1','0','0','0'],
    //         ['0','0','0','0','0']
    //         ]
    //   输出：1

    // 本地示例的预期输出：3
    public static void main(String[] args) {
        char[][] grid = {"11000".toCharArray(), "11000".toCharArray(),
                         "00100".toCharArray(), "00011".toCharArray()};
        System.out.println(new P0200().numIslands(grid));
    }
}
