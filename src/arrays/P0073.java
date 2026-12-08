// 73. 矩阵置零 · 中等
// 力扣原文：https://leetcode.cn/problems/set-matrix-zeroes/
// 题意：以原矩阵中的零为准，把这些零所在的整行和整列设为零。直接修改原矩阵。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package arrays;

import java.util.Arrays;

public class P0073 {
    public void setZeroes(int[][] matrix) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给定一个 m x n 的矩阵」…
    // 官方示例
    //   输入：matrix = [[1,1,1],[1,0,1],[1,1,1]]
    //   输出：[[1,0,1],[0,0,0],[1,0,1]]

    // 本地示例的预期输出：[[1, 0, 1], [0, 0, 0], [1, 0, 1]]
    public static void main(String[] args) {
        int[][] matrix = {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
        new P0073().setZeroes(matrix);
        System.out.println(Arrays.deepToString(matrix));
    }
}
