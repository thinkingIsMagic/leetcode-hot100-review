package linked.p0025;

import java.util.ArrayList;
import java.util.List;

/** 25. K 个一组翻转链表 */
public class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0, head);
        ListNode before = dummy;
        while (true) {
            ListNode last = before;
            for (int i = 0; i < k && last != null; i++) {
                last = last.next;
            }
            if (last == null) {
                return dummy.next;
            }
            ListNode after = last.next;
            ListNode previous = after;
            ListNode current = before.next;
            while (current != after) {
                ListNode next = current.next;
                current.next = previous;
                previous = current;
                current = next;
            }
            ListNode oldFirst = before.next;
            before.next = last;
            before = oldFirst;
        }
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(listValues(new Solution().reverseKGroup(list(1, 2, 3, 4, 5), 3)));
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
