// 437. 路径总和 III · 中等
// 力扣原文：https://leetcode.cn/problems/path-sum-iii/
// 题意：统计节点值之和等于 targetSum 的路径条数。起点和终点可任意选，但路径只可沿父节点走向子节点。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package tree;

import java.util.ArrayDeque;
import java.util.Queue;

public class P0437 {
    public int pathSum(TreeNode root, int targetSum) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给定一个二叉树的根节点 root」…
    // 官方示例
    //   输入：root = [10,5,-3,3,2,null,11,3,-2,null,1], targetSum = 8
    //   输出：3

    // 本地示例的预期输出：3
    public static void main(String[] args) {
        TreeNode root = tree(10, 5, -3, 3, 2, null, 11, 3, -2, null, 1);
        System.out.println(new P0437().pathSum(root, 8));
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
