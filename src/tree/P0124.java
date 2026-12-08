// 124. 二叉树中的最大路径和 · 困难
// 力扣原文：https://leetcode.cn/problems/binary-tree-maximum-path-sum/
// 题意：在非空二叉树中选择一条不重复经过节点的非空路径，使节点值之和最大。路径可以不经过根。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package tree;

import java.util.ArrayDeque;
import java.util.Queue;

public class P0124 {
    public int maxPathSum(TreeNode root) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「二叉树中的 路径 被定义为一条节点序列」…
    // 官方示例
    //   输入：root = [1,2,3]
    //   输出：6

    // 本地示例的预期输出：42
    public static void main(String[] args) {
        System.out.println(new P0124().maxPathSum(tree(-10, 9, 20, null, null, 15, 7)));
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
