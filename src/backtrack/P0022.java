// 22. 括号生成 · 中等
// 力扣原文：https://leetcode.cn/problems/generate-parentheses/
// 题意：生成 n 对括号可以组成的全部合法字符串。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package backtrack;

import java.util.List;

public class P0022 {
    public List<String> generateParenthesis(int n) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「数字 n 代表生成括号的对数」…
    // 官方示例
    //   输入：n = 3
    //   输出：["((()))","(()())","(())()","()(())","()()()"]

    // 本地示例的预期输出：[((())), (()()), (())(), ()(()), ()()()]
    public static void main(String[] args) {
        System.out.println(new P0022().generateParenthesis(3));
    }
}
