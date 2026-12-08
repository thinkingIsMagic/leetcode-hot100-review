// 295. 数据流的中位数 · 困难
// 力扣原文：https://leetcode.cn/problems/find-median-from-data-stream/
// 题意：实现支持逐次添加整数和随时查询当前中位数的数据结构。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package heap;

import java.util.List;

public class P0295 {
    static class MedianFinder {
        public MedianFinder() {
            // TODO 自己实现。
            throw new UnsupportedOperationException("请先完成题目方法");
        }

        public void addNum(int num) {
            // TODO 自己实现。
            throw new UnsupportedOperationException("请先完成题目方法");
        }

        public double findMedian() {
            // TODO 自己实现。
            throw new UnsupportedOperationException("请先完成题目方法");
        }
    }

    // 原文摘录：「中位数是有序整数列表中的中间值」…
    // 官方示例
    //   输入：["MedianFinder", "addNum", "addNum", "findMedian", "addNum", "findMedian"]
    //         [[], [1], [2], [], [3], []]
    //   输出：[null, null, null, 1.5, null, 2.0]

    // 本地示例的预期输出：[1.5, 2.0]
    public static void main(String[] args) {
        MedianFinder finder = new MedianFinder();
        finder.addNum(1);
        finder.addNum(2);
        double even = finder.findMedian();
        finder.addNum(3);
        System.out.println(List.of(even, finder.findMedian()));
    }
}
