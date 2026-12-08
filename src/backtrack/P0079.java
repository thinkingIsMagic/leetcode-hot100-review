// 79. 单词搜索 · 中等
// 力扣原文：https://leetcode.cn/problems/word-search/
// 题意：判断能否从字母网格的相邻格子依次拼出单词。只允许四方向移动，同一个格子在一条路径中至多用一次。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package backtrack;

public class P0079 {
    public boolean exist(char[][] board, String word) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给定一个 m x n 二维字符网格」…
    // 官方示例
    //   输入：board = [['A','B','C','E'],['S','F','C','S'],['A','D','E','E']], word = "ABCCED"
    //   输出：true

    // 本地示例的预期输出：true
    public static void main(String[] args) {
        char[][] board = {"ABCE".toCharArray(), "SFCS".toCharArray(), "ADEE".toCharArray()};
        System.out.println(new P0079().exist(board, "ABCCED"));
    }
}
