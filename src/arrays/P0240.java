// 240. 搜索二维矩阵 II · 中等
// 力扣原文：https://leetcode.cn/problems/search-a-2d-matrix-ii/
// 题意：判断 target 是否出现在一个各行从左到右非降、各列从上到下非降的矩阵中。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package arrays;

public class P0240 {
    public boolean searchMatrix(int[][] matrix, int target) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「编写一个高效的算法来搜索 m x n 矩阵」…
    // 官方示例
    //   输入：matrix = [[1,4,7,11,15],[2,5,8,12,19],[3,6,9,16,22],[10,13,14,17,24],[18,21,23,26,30]], target = 5
    //   输出：true

    // 本地示例的预期输出：true
    public static void main(String[] args) {
        int[][] matrix = {{1, 4, 7}, {2, 5, 8}, {3, 6, 9}};
        System.out.println(new P0240().searchMatrix(matrix, 6));
    }
}
