// 141. 环形链表 · 简单
// 力扣原文：https://leetcode.cn/problems/linked-list-cycle/
// 题意：判断从头节点反复沿 next 是否会再次到达同一节点。示例中的 pos 用于构造环，由评测控制。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package linked;

public class P0141 {
    public boolean hasCycle(ListNode head) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给你一个链表的头节点 head」…
    // 官方示例
    //   输入：head = [3,2,0,-4], pos = 1
    //   输出：true

    // 本地示例的预期输出：true
    public static void main(String[] args) {
        ListNode head = list(3, 2, 0, -4);
        head.next.next.next.next = head.next;
        System.out.println(new P0141().hasCycle(head));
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
