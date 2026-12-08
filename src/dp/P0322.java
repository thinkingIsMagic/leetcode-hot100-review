// 322. 零钱兑换 · 中等
// 力扣原文：https://leetcode.cn/problems/coin-change/
// 题意：给定若干可重复使用的面额，求恰好凑成 amount 所需的最少硬币数。无解时返回 −1。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package dp;

public class P0322 {
    public int coinChange(int[] coins, int amount) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给你一个整数数组 coins」…
    // 官方示例
    //   输入：coins = [1, 2, 5], amount = 11
    //   输出：3

    // 本地示例的预期输出：3
    public static void main(String[] args) {
        System.out.println(new P0322().coinChange(new int[]{1, 2, 5}, 11));
    }
}
