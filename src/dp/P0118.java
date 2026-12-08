// 118. 杨辉三角 · 简单
// 力扣原文：https://leetcode.cn/problems/pascals-triangle/
// 题意：生成指定行数的杨辉三角。每行两端为 1，内部值取自上方相邻的两个值。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package dp;

import java.util.List;

public class P0118 {
    public List<List<Integer>> generate(int numRows) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给定一个非负整数 numRows」…
    // 官方示例
    //   输入：numRows = 5
    //   输出：[[1],[1,1],[1,2,1],[1,3,3,1],[1,4,6,4,1]]

    // 本地示例的预期输出：[[1], [1, 1], [1, 2, 1], [1, 3, 3, 1], [1, 4, 6, 4, 1]]
    public static void main(String[] args) {
        System.out.println(new P0118().generate(5));
    }
}
