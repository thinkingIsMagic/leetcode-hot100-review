// 236. 二叉树的最近公共祖先 · 中等
// 力扣原文：https://leetcode.cn/problems/lowest-common-ancestor-of-a-binary-tree/
// 题意：在普通二叉树中找出两个给定节点的最低公共祖先。一个节点可以是自己的祖先。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package tree;

import java.util.ArrayDeque;
import java.util.Queue;

public class P0236 {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给定一个二叉树, 找到该树中两个指定节点的最」…
    // 官方示例
    //   输入：root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 1
    //   输出：3

    // 本地示例的预期输出：3
    public static void main(String[] args) {
        TreeNode root = tree(3, 5, 1, 6, 2, 0, 8);
        System.out.println(new P0236().lowestCommonAncestor(root, root.left, root.right).val);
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
