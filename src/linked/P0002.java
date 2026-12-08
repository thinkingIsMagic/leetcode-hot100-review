// 2. 两数相加 · 中等
// 力扣原文：https://leetcode.cn/problems/add-two-numbers/
// 题意：两个非负整数分别以逆序数字链表给出，每个节点是一位。用同样的表示形式返回它们的和。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package linked;

import java.util.ArrayList;
import java.util.List;

public class P0002 {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给你两个 非空 的链表」…
    // 官方示例
    //   输入：l1 = [2,4,3], l2 = [5,6,4]
    //   输出：[7,0,8]

    // 本地示例的预期输出：[0, 0, 1]
    public static void main(String[] args) {
        System.out.println(listValues(new P0002().addTwoNumbers(list(9, 9), list(1))));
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
