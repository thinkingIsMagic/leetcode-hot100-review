/*
 * 19. 删除链表的倒数第 N 个结点 · 中等
 * 力扣原文与完整约束：https://leetcode.cn/problems/remove-nth-node-from-end-of-list/
 *
 * 原文摘录：「给你一个链表，删除链表的倒数第 n 个结点」…
 * 题意：删除单链表中从尾部数第 n 个节点，返回新的头节点。进阶尝试只遍历一轮。
 *
 * 官方示例
 *   输入：head = [1,2,3,4,5], n = 2
 *   输出：[1,2,3,5]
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

public class P0019 {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 本地示例的预期输出：[1, 2, 3, 5]
    public static void main(String[] args) {
        System.out.println(listValues(new P0019().removeNthFromEnd(list(1, 2, 3, 4, 5), 2)));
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
