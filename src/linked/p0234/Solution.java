package linked.p0234;

/** 234. 回文链表 */
public class Solution {
    public boolean isPalindrome(ListNode head) {
        if (head == null) {
            return true;
        }
        ListNode mid = head;
        ListNode fast = head;
        while (fast.next != null && fast.next.next != null) {
            mid = mid.next;
            fast = fast.next.next;
        }
        ListNode second = reverse(mid.next);
        ListNode first = head;
        boolean equal = true;
        for (ListNode node = second; node != null; node = node.next) {
            if (first.val != node.val) {
                equal = false;
                break;
            }
            first = first.next;
        }
        mid.next = reverse(second);
        return equal;
    }

    private ListNode reverse(ListNode node) {
        ListNode previous = null;
        while (node != null) {
            ListNode next = node.next;
            node.next = previous;
            previous = node;
            node = next;
        }
        return previous;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().isPalindrome(list(1, 2, 2, 1)));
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
