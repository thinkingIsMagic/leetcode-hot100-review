// 19. 删除链表的倒数第 N 个结点 · 中等
// 力扣原文：https://leetcode.cn/problems/remove-nth-node-from-end-of-list/
// 题意：删除单链表中从尾部数第 n 个节点，返回新的头节点。进阶尝试只遍历一轮。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package linked;

import java.util.ArrayList;
import java.util.List;

public class P0019 {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给你一个链表，删除链表的倒数第 n 个结点」…
    // 官方示例
    //   输入：head = [1,2,3,4,5], n = 2
    //   输出：[1,2,3,5]

    // 本地示例的预期输出：[1, 2, 3, 5]
    public static void main(String[] args) {
        System.out.println(listValues(new P0019().removeNthFromEnd(list(1, 2, 3, 4, 5), 2)));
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
