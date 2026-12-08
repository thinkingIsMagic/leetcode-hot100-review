package divide.p0023;

import java.util.ArrayList;
import java.util.List;

/** 23. 合并 K 个升序链表 */
public class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        return mergeRange(lists, 0, lists.length);
    }

    private ListNode mergeRange(ListNode[] lists, int start, int end) {
        if (start == end) {
            return null;
        }
        if (start + 1 == end) {
            return lists[start];
        }
        int mid = start + (end - start) / 2;
        return merge(mergeRange(lists, start, mid), mergeRange(lists, mid, end));
    }

    private ListNode merge(ListNode a, ListNode b) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        while (a != null && b != null) {
            if (a.val <= b.val) {
                tail.next = a;
                a = a.next;
            } else {
                tail.next = b;
                b = b.next;
            }
            tail = tail.next;
        }
        tail.next = a == null ? b : a;
        return dummy.next;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        ListNode[] lists = {list(1, 4, 5), list(1, 3, 4), list(2, 6)};
        System.out.println(listValues(new Solution().mergeKLists(lists)));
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
}
