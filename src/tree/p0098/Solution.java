package tree.p0098;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

/** 98. 验证二叉搜索树 */
public class Solution {
    public boolean isValidBST(TreeNode root) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode current = root;
        long previous = Long.MIN_VALUE;
        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            current = stack.pop();
            if (current.val <= previous) {
                return false;
            }
            previous = current.val;
            current = current.right;
        }
        return true;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().isValidBST(tree(5, 1, 4, null, null, 3, 6)));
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
