// 74. 搜索二维矩阵 · 中等
// 力扣原文：https://leetcode.cn/problems/search-a-2d-matrix/
// 题意：矩阵每行非降序，且每行第一个值大于上一行末值。判断目标值是否存在，要求对数时间。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package binary;

public class P0074 {
    public boolean searchMatrix(int[][] matrix, int target) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给你一个满足下述两条属性的 m x n 整数」…
    // 官方示例
    //   输入：matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 3
    //   输出：true

    // 本地示例的预期输出：true
    public static void main(String[] args) {
        int[][] matrix = {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
        System.out.println(new P0074().searchMatrix(matrix, 3));
    }
}
