// 138. 随机链表的复制 · 中等
// 力扣原文：https://leetcode.cn/problems/copy-list-with-random-pointer/
// 题意：复制带 next 和 random 引用的链表。副本必须使用新的节点，同时保留值和原有的引用关系。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package linked;

import java.util.ArrayList;
import java.util.List;

public class P0138 {
    public Node copyRandomList(Node head) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给你一个长度为 n 的链表」…
    // 官方示例
    //   输入：head = [[7,null],[13,0],[11,4],[10,2],[1,0]]
    //   输出：[[7,null],[13,0],[11,4],[10,2],[1,0]]

    // 本地示例的预期输出：[[7, null], [13, 0], [11, 1]]
    public static void main(String[] args) {
        Node first = new Node(7);
        Node second = new Node(13);
        Node third = new Node(11);
        first.next = second;
        second.next = third;
        second.random = first;
        third.random = second;
        Node copy = new P0138().copyRandomList(first);
        List<Node> nodes = List.of(copy, copy.next, copy.next.next);
        List<String> pairs = new ArrayList<>();
        for (Node node : nodes) {
            String randomIndex = node.random == null ? "null" : String.valueOf(nodes.indexOf(node.random));
            pairs.add("[" + node.val + ", " + randomIndex + "]");
        }
        System.out.println(pairs);
    }

    // LeetCode 已提供 Node。本地运行时使用此定义。
    static class Node {
        int val;
        Node next;
        Node random;

        Node(int val) {
            this.val = val;
        }
    }
}
