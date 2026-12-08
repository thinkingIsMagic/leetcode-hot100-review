/*
 * 208. 实现 Trie (前缀树) · 中等
 * 力扣原文与完整约束：https://leetcode.cn/problems/implement-trie-prefix-tree/
 *
 * 原文摘录：「Trie（发音类似 "try"）或者说 前缀」…
 * 题意：实现支持插入、查询完整单词和判断是否存在指定前缀的数据结构。
 *
 * 官方示例
 *   输入：["Trie", "insert", "search", "search", "startsWith", "insert", "search"]
 *         [[], ["apple"], ["apple"], ["app"], ["app"], ["app"], ["app"]]
 *   输出：[null, null, true, false, true, null, true]
 *
 * 1. 读题：输入是什么？求什么？哪些约束会影响解法？
 *    输入与目标：____________________________________
 *    关键约束和识别线索：____________________________
 *
 * 2. 先想最直接的做法。它重复算了什么，或者慢在哪里？
 *    暴力解与瓶颈：__________________________________
 *
 * 3. 从瓶颈找优化。可拆小问题、复用结果、缩小范围，还是能证明局部选择成立？
 *    我选择的做法：__________________________________
 *    为什么可行：____________________________________
 *
 * 4. 选一个小输入手推 2 至 3 步，记下中间状态。
 *    第 1 步：_______________________________________
 *    第 2 步：_______________________________________
 *    第 3 步：_______________________________________
 *
 * 5. 写代码前确定框架和边界，写完再记录复杂度。
 *    框架与边界用例：________________________________
 *    时间：__________________  空间：________________
 */
package graph;

import java.util.List;

public class P0208 {
    // 本地示例的预期输出：[true, false, true, true]
    public static void main(String[] args) {
        Trie trie = new Trie();
        trie.insert("apple");
        boolean word = trie.search("apple");
        boolean shorterWord = trie.search("app");
        boolean prefix = trie.startsWith("app");
        trie.insert("app");
        System.out.println(List.of(word, shorterWord, prefix, trie.search("app")));
    }
}

class Trie {
    public Trie() {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    public void insert(String word) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    public boolean search(String word) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    public boolean startsWith(String prefix) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }
}
