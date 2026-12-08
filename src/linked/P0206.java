// 206. 反转链表 · 简单
// 力扣原文：https://leetcode.cn/problems/reverse-linked-list/
// 题意：反转单链表，返回反转后的头节点。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package linked;

import java.util.ArrayList;
import java.util.List;

public class P0206 {
    public ListNode reverseList(ListNode head) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给你单链表的头节点 head」…
    // 官方示例
    //   输入：head = [1,2,3,4,5]
    //   输出：[5,4,3,2,1]

    // 本地示例的预期输出：[5, 4, 3, 2, 1]
    public static void main(String[] args) {
        System.out.println(listValues(new P0206().reverseList(list(1, 2, 3, 4, 5))));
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
