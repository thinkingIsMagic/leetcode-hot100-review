// 51. N 皇后 · 困难
// 力扣原文：https://leetcode.cn/problems/n-queens/
// 题意：把 n 个皇后放在 n×n 棋盘上，使任意两个皇后不在同一行、列或对角线。返回所有棋盘布局。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package backtrack;

import java.util.List;

public class P0051 {
    public List<List<String>> solveNQueens(int n) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「按照国际象棋的规则」…
    // 官方示例
    //   输入：n = 4
    //   输出：[[".Q..","...Q","Q...","..Q."],["..Q.","Q...","...Q",".Q.."]]

    // 本地示例的预期输出：[[.Q.., ...Q, Q..., ..Q.], [..Q., Q..., ...Q, .Q..]]
    public static void main(String[] args) {
        System.out.println(new P0051().solveNQueens(4));
    }
}
