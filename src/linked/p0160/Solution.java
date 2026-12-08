package linked.p0160;

/** 160. 相交链表 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode a = headA;
        ListNode b = headB;
        while (a != b) {
            a = a == null ? headB : a.next;
            b = b == null ? headA : b.next;
        }
        return a;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        ListNode common = list(8, 4, 5);
        ListNode a = list(4, 1);
        a.next.next = common;
        ListNode b = list(5, 6, 1);
        b.next.next.next = common;
        System.out.println(new Solution().getIntersectionNode(a, b).val);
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
}

// LeetCode 已提供 ListNode。本地运行时使用此定义。
class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
    }
}
