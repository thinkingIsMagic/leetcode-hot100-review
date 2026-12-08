// 239. 滑动窗口最大值 · 困难
// 力扣原文：https://leetcode.cn/problems/sliding-window-maximum/
// 题意：长度为 k 的窗口从数组最左端逐步右移，返回每个完整窗口中的最大元素。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package window;

import java.util.Arrays;

public class P0239 {
    public int[] maxSlidingWindow(int[] nums, int k) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给你一个整数数组 nums」…
    // 官方示例
    //   输入：nums = [1,3,-1,-3,5,3,6,7], k = 3
    //   输出：[3,3,5,5,6,7]

    // 本地示例的预期输出：[3, 3, 5, 5, 6, 7]
    public static void main(String[] args) {
        System.out.println(Arrays.toString(new P0239().maxSlidingWindow(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3)));
    }
}
