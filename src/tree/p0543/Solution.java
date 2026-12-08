package tree.p0543;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

/** 543. 二叉树的直径 */
public class Solution {
    public int diameterOfBinaryTree(TreeNode root) {
        if (root == null) {
            return 0;
        }
        Deque<TreeNode> pending = new ArrayDeque<>();
        Deque<TreeNode> postorder = new ArrayDeque<>();
        pending.push(root);
        while (!pending.isEmpty()) {
            TreeNode node = pending.pop();
            postorder.push(node);
            if (node.left != null) {
                pending.push(node.left);
            }
            if (node.right != null) {
                pending.push(node.right);
            }
        }
        Map<TreeNode, Integer> heights = new HashMap<>();
        int best = 0;
        while (!postorder.isEmpty()) {
            TreeNode node = postorder.pop();
            int left = heights.getOrDefault(node.left, 0);
            int right = heights.getOrDefault(node.right, 0);
            best = Math.max(best, left + right);
            heights.put(node, 1 + Math.max(left, right));
        }
        return best;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().diameterOfBinaryTree(tree(1, 2, 3, 4, 5)));
    }

    private static TreeNode tree(Integer... values) {
        if (values.length == 0 || values[0] == null) {
            return null;
        }
        TreeNode root = new TreeNode(values[0]);
        Queue<TreeNode> parents = new ArrayDeque<>();
        parents.add(root);
        int i = 1;
        while (i < values.length && !parents.isEmpty()) {
            TreeNode parent = parents.remove();
            if (values[i] != null) {
                parent.left = new TreeNode(values[i]);
                parents.add(parent.left);
            }
            i++;
            if (i < values.length && values[i] != null) {
                parent.right = new TreeNode(values[i]);
                parents.add(parent.right);
            }
            i++;
        }
        return root;
    }
}

// LeetCode 已提供 TreeNode。本地运行时使用此定义。
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
