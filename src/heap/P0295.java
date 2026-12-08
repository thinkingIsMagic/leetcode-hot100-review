/*
 * 295. 数据流的中位数 · 困难
 * 力扣原文与完整约束：https://leetcode.cn/problems/find-median-from-data-stream/
 *
 * 原文摘录：「中位数是有序整数列表中的中间值」…
 * 题意：实现支持逐次添加整数和随时查询当前中位数的数据结构。
 *
 * 官方示例
 *   输入：["MedianFinder", "addNum", "addNum", "findMedian", "addNum", "findMedian"]
 *         [[], [1], [2], [], [3], []]
 *   输出：[null, null, null, 1.5, null, 2.0]
 *
 * 1. 读题：输入是什么？求什么？哪些约束会影响解法？
 *    输入与目标：____________________________________
 *    关键约束和识别线索：____________________________
 *
 * 2. 先想最直接的做法。它重复算了什么，或者慢在哪里？
 *    暴力解与瓶颈：__________________________________
 *
 * 3. 从瓶颈找优化。可拆小问题、复用结果、缩小范围，还是能证明局部选择成立？
 *    我选择的做法：__________________________________
 *    为什么可行：____________________________________
 *
 * 4. 选一个小输入手推 2 至 3 步，记下中间状态。
 *    第 1 步：_______________________________________
 *    第 2 步：_______________________________________
 *    第 3 步：_______________________________________
 *
 * 5. 写代码前确定框架和边界，写完再记录复杂度。
 *    框架与边界用例：________________________________
 *    时间：__________________  空间：________________
 */
package heap;

import java.util.List;

public class P0295 {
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

class MedianFinder {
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
