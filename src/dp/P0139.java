// 139. 单词拆分 · 中等
// 力扣原文：https://leetcode.cn/problems/word-break/
// 题意：判断字符串是否能完整拆成一个或多个词典单词。词典中的词可以重复使用。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package dp;

import java.util.List;

public class P0139 {
    public boolean wordBreak(String s, List<String> wordDict) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给你一个字符串 s 和一个字符串列表」…
    // 官方示例
    //   输入：s = "leetcode", wordDict = ["leet", "code"]
    //   输出：true

    // 本地示例的预期输出：true
    public static void main(String[] args) {
        System.out.println(new P0139().wordBreak("leetcode", List.of("leet", "code")));
    }
}
