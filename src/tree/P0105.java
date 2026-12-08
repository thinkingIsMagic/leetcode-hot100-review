// 105. 从前序与中序遍历序列构造二叉树 · 中等
// 力扣原文：https://leetcode.cn/problems/construct-binary-tree-from-preorder-and-inorder-traversal/
// 题意：根据节点值互异的二叉树的前序和中序遍历结果，还原整棵树并返回根节点。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package tree;

import java.util.ArrayList;
import java.util.List;

public class P0105 {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给定两个整数数组 preorder 和」…
    // 官方示例
    //   输入：preorder = [3,9,20,15,7], inorder = [9,3,15,20,7]
    //   输出：[3,9,20,null,null,15,7]

    // 本地示例的预期输出：[3, 9, 20, null, null, 15, 7]
    public static void main(String[] args) {
        int[] preorder = {3, 9, 20, 15, 7};
        int[] inorder = {9, 3, 15, 20, 7};
        System.out.println(treeValues(new P0105().buildTree(preorder, inorder)));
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

    // LeetCode 已提供 TreeNode。本地运行时使用此定义。
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
}
