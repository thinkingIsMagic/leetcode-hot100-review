package divide.p0148;

import java.util.ArrayList;
import java.util.List;

/** 148. 排序链表 */
public class Solution {
    public ListNode sortList(ListNode head) {
        int size = 0;
        for (ListNode node = head; node != null; node = node.next) {
            size++;
        }
        ListNode dummy = new ListNode(0, head);
        for (int width = 1; width < size; width *= 2) {
            ListNode current = dummy.next;
            ListNode tail = dummy;
            while (current != null) {
                ListNode left = current;
                ListNode right = split(left, width);
                current = split(right, width);
                tail = mergeAfter(tail, left, right);
            }
        }
        return dummy.next;
    }

    private ListNode split(ListNode first, int width) {
        if (first == null) {
            return null;
        }
        for (int i = 1; i < width && first.next != null; i++) {
            first = first.next;
        }
        ListNode next = first.next;
        first.next = null;
        return next;
    }

    private ListNode mergeAfter(ListNode tail, ListNode left, ListNode right) {
        while (left != null && right != null) {
            if (left.val <= right.val) {
                tail.next = left;
                left = left.next;
            } else {
                tail.next = right;
                right = right.next;
            }
            tail = tail.next;
        }
        tail.next = left == null ? right : left;
        while (tail.next != null) {
            tail = tail.next;
        }
        return tail;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(listValues(new Solution().sortList(list(4, 2, 1, 3, -1))));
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
