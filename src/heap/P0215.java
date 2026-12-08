// 215. 数组中的第K个最大元素 · 中等
// 力扣原文：https://leetcode.cn/problems/kth-largest-element-in-an-array/
// 题意：求未排序数组按从大到小排列后的第 k 个值。相同的值分别占用名次。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package heap;

public class P0215 {
    public int findKthLargest(int[] nums, int k) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给定整数数组 nums 和整数 k」…
    // 官方示例
    //   输入：[3,2,1,5,6,4], k = 2
    //   输出：5

    // 本地示例的预期输出：4
    public static void main(String[] args) {
        System.out.println(new P0215().findKthLargest(new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4));
    }
}
