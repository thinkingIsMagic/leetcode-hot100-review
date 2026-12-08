// 394. 字符串解码 · 中等
// 力扣原文：https://leetcode.cn/problems/decode-string/
// 题意：按 k[片段] 表示重复 k 次的规则解码字符串。编码允许嵌套，输入保证有效。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package stack;

public class P0394 {
    public String decodeString(String s) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给定一个经过编码的字符串」…
    // 官方示例
    //   输入：s = "3[a]2[bc]"
    //   输出："aaabcbc"

    // 本地示例的预期输出：accaccacc
    public static void main(String[] args) {
        System.out.println(new P0394().decodeString("3[a2[c]]"));
    }
}
