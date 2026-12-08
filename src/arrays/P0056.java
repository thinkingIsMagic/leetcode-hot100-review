// 56. 合并区间 · 中等
// 力扣原文：https://leetcode.cn/problems/merge-intervals/
// 题意：合并所有相互重叠的闭区间，使结果覆盖原来的范围且彼此不重叠。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package arrays;

import java.util.Arrays;

public class P0056 {
    public int[][] merge(int[][] intervals) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「以数组 intervals 表示若干个区间的」…
    // 官方示例
    //   输入：intervals = [[1,3],[2,6],[8,10],[15,18]]
    //   输出：[[1,6],[8,10],[15,18]]

    // 本地示例的预期输出：[[1, 6], [8, 10], [15, 18]]
    public static void main(String[] args) {
        int[][] intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        System.out.println(Arrays.deepToString(new P0056().merge(intervals)));
    }
}
