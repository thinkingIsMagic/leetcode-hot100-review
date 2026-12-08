// 24. 两两交换链表中的节点 · 中等
// 力扣原文：https://leetcode.cn/problems/swap-nodes-in-pairs/
// 题意：每两个相邻节点交换位置并返回新头，剩余的单节点保留。只可交换节点连接关系。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package linked;

import java.util.ArrayList;
import java.util.List;

public class P0024 {
    public ListNode swapPairs(ListNode head) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给你一个链表，两两交换其中相邻的节点，并返回」…
    // 官方示例
    //   输入：head = [1,2,3,4]
    //   输出：[2,1,4,3]

    // 本地示例的预期输出：[2, 1, 4, 3, 5]
    public static void main(String[] args) {
        System.out.println(listValues(new P0024().swapPairs(list(1, 2, 3, 4, 5))));
    }

    private static ListNode list(int... values) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int value : values) {
            tail.next = new ListNode(value);
            tail = tail.next;
        }
        return dummy.next;
    }

    private static List<Integer> listValues(ListNode head) {
        List<Integer> values = new ArrayList<>();
        for (ListNode node = head; node != null; node = node.next) {
            values.add(node.val);
        }
        return values;
    }

    // LeetCode 已提供 ListNode。本地运行时使用此定义。
    static class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }
}
