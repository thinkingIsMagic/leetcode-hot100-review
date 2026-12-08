/*
 * 138. 随机链表的复制 · 中等
 * 力扣原文与完整约束：https://leetcode.cn/problems/copy-list-with-random-pointer/
 *
 * 原文摘录：「给你一个长度为 n 的链表」…
 * 题意：复制带 next 和 random 引用的链表。副本必须使用新的节点，同时保留值和原有的引用关系。
 *
 * 官方示例
 *   输入：head = [[7,null],[13,0],[11,4],[10,2],[1,0]]
 *   输出：[[7,null],[13,0],[11,4],[10,2],[1,0]]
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
package linked;

import java.util.ArrayList;
import java.util.List;

public class P0138 {
    public Node copyRandomList(Node head) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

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
