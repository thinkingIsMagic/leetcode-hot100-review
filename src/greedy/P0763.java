// 763. 划分字母区间 · 中等
// 力扣原文：https://leetcode.cn/problems/partition-labels/
// 题意：将字符串切成尽量多的连续片段，每个字母只能出现在其中一个片段。按原顺序返回各段长度。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package greedy;

import java.util.List;

public class P0763 {
    public List<Integer> partitionLabels(String s) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给你一个字符串 s」…
    // 官方示例
    //   输入：s = "ababcbacadefegdehijhklij"
    //   输出：[9,7,8]

    // 本地示例的预期输出：[9, 7, 8]
    public static void main(String[] args) {
        System.out.println(new P0763().partitionLabels("ababcbacadefegdehijhklij"));
    }
}
