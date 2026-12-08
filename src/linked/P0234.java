// 234. 回文链表 · 简单
// 力扣原文：https://leetcode.cn/problems/palindrome-linked-list/
// 题意：判断单链表从头到尾的值序列是否为回文。进阶要求线性时间和常数额外空间。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package linked;

public class P0234 {
    public boolean isPalindrome(ListNode head) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给你一个单链表的头节点 head」…
    // 官方示例
    //   输入：head = [1,2,2,1]
    //   输出：true

    // 本地示例的预期输出：true
    public static void main(String[] args) {
        System.out.println(new P0234().isPalindrome(list(1, 2, 2, 1)));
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
