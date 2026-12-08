// 21. 合并两个有序链表 · 简单
// 力扣原文：https://leetcode.cn/problems/merge-two-sorted-lists/
// 题意：将两条非降序链表的节点合并成一条非降序链表，返回新头节点。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package linked;

import java.util.ArrayList;
import java.util.List;

public class P0021 {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给定两个已排序链表的头节点 list1 和」…
    // 官方示例
    //   输入：l1 = [1,2,4], l2 = [1,3,4]
    //   输出：[1,1,2,3,4,4]

    // 本地示例的预期输出：[1, 1, 2, 3, 4, 4]
    public static void main(String[] args) {
        System.out.println(listValues(new P0021().mergeTwoLists(list(1, 2, 4), list(1, 3, 4))));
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
