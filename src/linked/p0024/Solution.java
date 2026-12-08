package linked.p0024;

import java.util.ArrayList;
import java.util.List;

/** 24. 两两交换链表中的节点 */
public class Solution {
    public ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0, head);
        ListNode before = dummy;
        while (before.next != null && before.next.next != null) {
            ListNode first = before.next;
            ListNode second = first.next;
            first.next = second.next;
            second.next = first;
            before.next = second;
            before = first;
        }
        return dummy.next;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(listValues(new Solution().swapPairs(list(1, 2, 3, 4, 5))));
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
}

// LeetCode 已提供 ListNode。本地运行时使用此定义。
class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}
