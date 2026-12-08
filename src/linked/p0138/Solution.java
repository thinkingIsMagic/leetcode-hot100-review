package linked.p0138;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** 138. 随机链表的复制 */
public class Solution {
    public Node copyRandomList(Node head) {
        Map<Node, Node> copies = new HashMap<>();
        for (Node node = head; node != null; node = node.next) {
            copies.put(node, new Node(node.val));
        }
        for (Node node = head; node != null; node = node.next) {
            Node copy = copies.get(node);
            copy.next = copies.get(node.next);
            copy.random = copies.get(node.random);
        }
        return copies.get(head);
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        Node first = new Node(7);
        Node second = new Node(13);
        Node third = new Node(11);
        first.next = second;
        second.next = third;
        second.random = first;
        third.random = second;
        Node copy = new Solution().copyRandomList(first);
        List<Node> nodes = List.of(copy, copy.next, copy.next.next);
        List<String> pairs = new ArrayList<>();
        for (Node node : nodes) {
            String randomIndex = node.random == null ? "null" : String.valueOf(nodes.indexOf(node.random));
            pairs.add("[" + node.val + ", " + randomIndex + "]");
        }
        System.out.println(pairs);
    }
}

// LeetCode 已提供 Node。本地运行时使用此定义。
class Node {
    int val;
    Node next;
    Node random;

    Node(int val) {
        this.val = val;
    }
}
