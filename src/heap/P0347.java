// 347. 前 K 个高频元素 · 中等
// 力扣原文：https://leetcode.cn/problems/top-k-frequent-elements/
// 题意：返回出现频率最高的 k 个元素，输出顺序不限。题目保证结果集合唯一。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package heap;

import java.util.Arrays;

public class P0347 {
    public int[] topKFrequent(int[] nums, int k) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给你一个整数数组 nums 和一个整数 k」…
    // 官方示例
    //   输入：nums = [1,1,1,2,2,3], k = 2
    //   输出：[1,2]

    // 本地示例的预期输出：[1, 2]
    public static void main(String[] args) {
        System.out.println(Arrays.toString(new P0347().topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2)));
    }
}
