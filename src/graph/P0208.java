// 208. 实现 Trie (前缀树) · 中等
// 力扣原文：https://leetcode.cn/problems/implement-trie-prefix-tree/
// 题意：实现支持插入、查询完整单词和判断是否存在指定前缀的数据结构。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package graph;

import java.util.List;

public class P0208 {
    static class Trie {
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

    // 原文摘录：「Trie（发音类似 "try"）或者说 前缀」…
    // 官方示例
    //   输入：["Trie", "insert", "search", "search", "startsWith", "insert", "search"]
    //         [[], ["apple"], ["apple"], ["app"], ["app"], ["app"], ["app"]]
    //   输出：[null, null, true, false, true, null, true]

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
