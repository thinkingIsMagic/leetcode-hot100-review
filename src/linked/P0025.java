// 25. K 个一组翻转链表 · 困难
// 力扣原文：https://leetcode.cn/problems/reverse-nodes-in-k-group/
// 题意：每组 k 个节点按组反转，末尾不足 k 个的保持不变。只改变链接关系，进阶要求常数额外空间。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package linked;

import java.util.ArrayList;
import java.util.List;

public class P0025 {
    public ListNode reverseKGroup(ListNode head, int k) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给你链表的头节点 head」…
    // 官方示例
    //   输入：head = [1,2,3,4,5], k = 2
    //   输出：[2,1,4,3,5]

    // 本地示例的预期输出：[3, 2, 1, 4, 5]
    public static void main(String[] args) {
        System.out.println(listValues(new P0025().reverseKGroup(list(1, 2, 3, 4, 5), 3)));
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
