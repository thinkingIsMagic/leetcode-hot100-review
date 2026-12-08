// 23. 合并 K 个升序链表 · 困难
// 力扣原文：https://leetcode.cn/problems/merge-k-sorted-lists/
// 题意：给出 k 条非降序链表，把它们合并成一条非降序链表并返回新头。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package divide;

import java.util.ArrayList;
import java.util.List;

public class P0023 {
    public ListNode mergeKLists(ListNode[] lists) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给你一个链表数组，每个链表都已经按升序排列」…
    // 官方示例
    //   输入：lists = [[1,4,5],[1,3,4],[2,6]]
    //   输出：[1,1,2,3,4,4,5,6]

    // 本地示例的预期输出：[1, 1, 2, 3, 4, 4, 5, 6]
    public static void main(String[] args) {
        ListNode[] lists = {list(1, 4, 5), list(1, 3, 4), list(2, 6)};
        System.out.println(listValues(new P0023().mergeKLists(lists)));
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
