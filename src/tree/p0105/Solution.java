package tree.p0105;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** 105. 从前序与中序遍历序列构造二叉树 */
public class Solution {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer, Integer> positions = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            positions.put(inorder[i], i);
        }
        return build(preorder, 0, 0, inorder.length, positions);
    }

    private TreeNode build(int[] preorder, int start, int left, int right,
                           Map<Integer, Integer> positions) {
        if (left == right) {
            return null;
        }
        TreeNode root = new TreeNode(preorder[start]);
        int mid = positions.get(root.val);
        root.left = build(preorder, start + 1, left, mid, positions);
        root.right = build(preorder, start + 1 + mid - left, mid + 1, right, positions);
        return root;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        int[] preorder = {3, 9, 20, 15, 7};
        int[] inorder = {9, 3, 15, 20, 7};
        System.out.println(treeValues(new Solution().buildTree(preorder, inorder)));
    }

    private static List<Integer> treeValues(TreeNode root) {
        List<Integer> values = new ArrayList<>();
        List<TreeNode> levelOrder = new ArrayList<>();
        levelOrder.add(root);
        for (int i = 0; i < levelOrder.size(); i++) {
            TreeNode node = levelOrder.get(i);
            if (node == null) {
                values.add(null);
            } else {
                values.add(node.val);
                levelOrder.add(node.left);
                levelOrder.add(node.right);
            }
        }
        while (!values.isEmpty() && values.get(values.size() - 1) == null) {
            values.remove(values.size() - 1);
        }
        return values;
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
