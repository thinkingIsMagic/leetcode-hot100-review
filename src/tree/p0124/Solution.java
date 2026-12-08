package tree.p0124;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

/** 124. 二叉树中的最大路径和 */
public class Solution {
    public int maxPathSum(TreeNode root) {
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
        Map<TreeNode, Integer> gains = new HashMap<>();
        int best = Integer.MIN_VALUE;
        while (!postorder.isEmpty()) {
            TreeNode node = postorder.pop();
            int left = Math.max(0, gains.getOrDefault(node.left, 0));
            int right = Math.max(0, gains.getOrDefault(node.right, 0));
            best = Math.max(best, node.val + left + right);
            gains.put(node, node.val + Math.max(left, right));
        }
        return best;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().maxPathSum(tree(-10, 9, 20, null, null, 15, 7)));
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
