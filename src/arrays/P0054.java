// 54. 螺旋矩阵 · 中等
// 力扣原文：https://leetcode.cn/problems/spiral-matrix/
// 题意：从矩阵左上角开始，按顺时针螺旋顺序返回全部元素。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package arrays;

import java.util.List;

public class P0054 {
    public List<Integer> spiralOrder(int[][] matrix) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给你一个 m 行 n 列的矩阵 matrix」…
    // 官方示例
    //   输入：matrix = [[1,2,3],[4,5,6],[7,8,9]]
    //   输出：[1,2,3,6,9,8,7,4,5]

    // 本地示例的预期输出：[1, 2, 3, 6, 9, 8, 7, 4, 5]
    public static void main(String[] args) {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        System.out.println(new P0054().spiralOrder(matrix));
    }
}
