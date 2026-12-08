// 160. 相交链表 · 简单
// 力扣原文：https://leetcode.cn/problems/intersection-of-two-linked-lists/
// 题意：返回两条单链表首次共享的节点，没有交点时返回 null。判断依据是节点身份，并保持链表原结构。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package linked;

public class P0160 {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给你两个单链表的头节点 headA 和」…
    // 官方示例
    //   输入：intersectVal = 8, listA = [4,1,8,4,5], listB = [5,6,1,8,4,5], skipA = 2, skipB = 3
    //   输出：Intersected at '8'

    // 本地示例的预期输出：8
    public static void main(String[] args) {
        ListNode common = list(8, 4, 5);
        ListNode a = list(4, 1);
        a.next.next = common;
        ListNode b = list(5, 6, 1);
        b.next.next.next = common;
        System.out.println(new P0160().getIntersectionNode(a, b).val);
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
