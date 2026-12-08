// 48. 旋转图像 · 中等
// 力扣原文：https://leetcode.cn/problems/rotate-image/
// 题意：将正方形矩阵顺时针旋转 90 度，直接在原矩阵上完成。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package arrays;

import java.util.Arrays;

public class P0048 {
    public void rotate(int[][] matrix) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给定一个 n × n 的二维矩阵」…
    // 官方示例
    //   输入：matrix = [[1,2,3],[4,5,6],[7,8,9]]
    //   输出：[[7,4,1],[8,5,2],[9,6,3]]

    // 本地示例的预期输出：[[7, 4, 1], [8, 5, 2], [9, 6, 3]]
    public static void main(String[] args) {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        new P0048().rotate(matrix);
        System.out.println(Arrays.deepToString(matrix));
    }
}
