// 148. 排序链表 · 中等
// 力扣原文：https://leetcode.cn/problems/sort-list/
// 题意：将链表节点按值升序排列并返回新的头。进阶要求 O(n log n) 时间和常数额外空间。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package divide;

import java.util.ArrayList;
import java.util.List;

public class P0148 {
    public ListNode sortList(ListNode head) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给你链表的头结点 head」…
    // 官方示例
    //   输入：head = [4,2,1,3]
    //   输出：[1,2,3,4]

    // 本地示例的预期输出：[-1, 1, 2, 3, 4]
    public static void main(String[] args) {
        System.out.println(listValues(new P0148().sortList(list(4, 2, 1, 3, -1))));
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
