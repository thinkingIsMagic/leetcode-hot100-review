// 739. 每日温度 · 中等
// 力扣原文：https://leetcode.cn/problems/daily-temperatures/
// 题意：对每一天返回离下一次更高温度还要等几天。如果之后没有更暖的一天，该位置返回 0。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package stack;

import java.util.Arrays;

public class P0739 {
    public int[] dailyTemperatures(int[] temperatures) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给定一个整数数组 temperatures」…
    // 官方示例
    //   输入：temperatures = [73,74,75,71,69,72,76,73]
    //   输出：[1,1,4,2,1,1,0,0]

    // 本地示例的预期输出：[1, 1, 4, 2, 1, 1, 0, 0]
    public static void main(String[] args) {
        System.out.println(Arrays.toString(new P0739().dailyTemperatures(new int[]{73, 74, 75, 71, 69, 72, 76, 73})));
    }
}
