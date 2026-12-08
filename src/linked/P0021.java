/*
 * 21. 合并两个有序链表 · 简单
 * 力扣原文与完整约束：https://leetcode.cn/problems/merge-two-sorted-lists/
 *
 * 原文摘录：「给定两个已排序链表的头节点 list1 和」…
 * 题意：将两条非降序链表的节点合并成一条非降序链表，返回新头节点。
 *
 * 官方示例
 *   输入：l1 = [1,2,4], l2 = [1,3,4]
 *   输出：[1,1,2,3,4,4]
 *
 * 1. 读题：输入是什么？求什么？哪些约束会影响解法？
 *    输入与目标：____________________________________
 *    关键约束和识别线索：____________________________
 *
 * 2. 先想最直接的做法。它重复算了什么，或者慢在哪里？
 *    暴力解与瓶颈：__________________________________
 *
 * 3. 从瓶颈找优化。可拆小问题、复用结果、缩小范围，还是能证明局部选择成立？
 *    我选择的做法：__________________________________
 *    为什么可行：____________________________________
 *
 * 4. 选一个小输入手推 2 至 3 步，记下中间状态。
 *    第 1 步：_______________________________________
 *    第 2 步：_______________________________________
 *    第 3 步：_______________________________________
 *
 * 5. 写代码前确定框架和边界，写完再记录复杂度。
 *    框架与边界用例：________________________________
 *    时间：__________________  空间：________________
 */
package linked;

import java.util.ArrayList;
import java.util.List;

public class P0021 {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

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
