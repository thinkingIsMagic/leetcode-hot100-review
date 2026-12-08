// 142. 环形链表 II · 中等
// 力扣原文：https://leetcode.cn/problems/linked-list-cycle-ii/
// 题意：返回单链表开始进入环的那个节点，无环时返回 null。保持链表结构不变。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package linked;

public class P0142 {
    public ListNode detectCycle(ListNode head) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给定一个链表的头节点 head」…
    // 官方示例
    //   输入：head = [3,2,0,-4], pos = 1
    //   输出：返回索引为 1 的链表节点

    // 本地示例的预期输出：2
    public static void main(String[] args) {
        ListNode head = list(3, 2, 0, -4);
        head.next.next.next.next = head.next;
        System.out.println(new P0142().detectCycle(head).val);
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
