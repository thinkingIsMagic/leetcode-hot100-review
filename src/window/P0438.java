// 438. 找到字符串中所有字母异位词 · 中等
// 力扣原文：https://leetcode.cn/problems/find-all-anagrams-in-a-string/
// 题意：返回 s 中所有与 p 的字符种类和频次完全一致的连续片段的起始下标，顺序不限。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package window;

import java.util.List;

public class P0438 {
    public List<Integer> findAnagrams(String s, String p) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给定两个字符串 s 和 p」…
    // 官方示例
    //   输入：s = "cbaebabacd", p = "abc"
    //   输出：[0,6]

    // 本地示例的预期输出：[0, 6]
    public static void main(String[] args) {
        System.out.println(new P0438().findAnagrams("cbaebabacd", "abc"));
    }
}
