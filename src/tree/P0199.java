// 199. 二叉树的右视图 · 中等
// 力扣原文：https://leetcode.cn/problems/binary-tree-right-side-view/
// 题意：从右侧观察二叉树，返回由上到下各层可见的节点值。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package tree;

import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;

public class P0199 {
    public List<Integer> rightSideView(TreeNode root) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给定一个二叉树的 根节点 root」…
    // 官方示例
    //   输入：root = [1,2,3,null,5,null,4]
    //   输出：[1,3,4]

    // 本地示例的预期输出：[1, 3, 4]
    public static void main(String[] args) {
        System.out.println(new P0199().rightSideView(tree(1, 2, 3, null, 5, null, 4)));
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
