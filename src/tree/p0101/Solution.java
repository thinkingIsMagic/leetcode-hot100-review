package tree.p0101;

import java.util.ArrayDeque;
import java.util.Queue;

/** 101. 对称二叉树 */
public class Solution {
    public boolean isSymmetric(TreeNode root) {
        return root == null || mirrors(root.left, root.right);
    }

    private boolean mirrors(TreeNode left, TreeNode right) {
        if (left == null || right == null) {
            return left == right;
        }
        return left.val == right.val
                && mirrors(left.left, right.right)
                && mirrors(left.right, right.left);
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().isSymmetric(tree(1, 2, 2, 3, 4, 4, 3)));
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
