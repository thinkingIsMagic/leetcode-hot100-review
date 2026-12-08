// 4. 寻找两个正序数组的中位数 · 困难
// 力扣原文：https://leetcode.cn/problems/median-of-two-sorted-arrays/
// 题意：求两个升序数组合起来的中位数。至少一个数组非空，要求对数时间。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package binary;

public class P0004 {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给定两个大小分别为 m 和 n 的正序」…
    // 官方示例
    //   输入：nums1 = [1,3], nums2 = [2]
    //   输出：2.00000

    // 本地示例的预期输出：2.5
    public static void main(String[] args) {
        System.out.println(new P0004().findMedianSortedArrays(new int[]{1, 2}, new int[]{3, 4}));
    }
}
