// 131. 分割回文串 · 中等
// 力扣原文：https://leetcode.cn/problems/palindrome-partitioning/
// 题意：将字符串切成若干非空连续片段，每段都要是回文。返回所有合法切分。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package backtrack;

import java.util.List;

public class P0131 {
    public List<List<String>> partition(String s) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给你一个字符串 s」…
    // 官方示例
    //   输入：s = "aab"
    //   输出：[["a","a","b"],["aa","b"]]

    // 本地示例的预期输出：[[a, a, b], [aa, b]]
    public static void main(String[] args) {
        System.out.println(new P0131().partition("aab"));
    }
}
