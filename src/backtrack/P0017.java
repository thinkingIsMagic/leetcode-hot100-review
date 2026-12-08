// 17. 电话号码的字母组合 · 中等
// 力扣原文：https://leetcode.cn/problems/letter-combinations-of-a-phone-number/
// 题意：按电话按键中 2 至 9 对应的字母，为给定数字串枚举所有字母组合。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package backtrack;

import java.util.List;

public class P0017 {
    public List<String> letterCombinations(String digits) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给定一个仅包含数字 2-9 的字符串」…
    // 官方示例
    //   输入：digits = "23"
    //   输出：["ad","ae","af","bd","be","bf","cd","ce","cf"]

    // 本地示例的预期输出：[ad, ae, af, bd, be, bf, cd, ce, cf]
    public static void main(String[] args) {
        System.out.println(new P0017().letterCombinations("23"));
    }
}
