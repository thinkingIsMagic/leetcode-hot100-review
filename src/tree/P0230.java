// 230. 二叉搜索树中第 K 小的元素 · 中等
// 力扣原文：https://leetcode.cn/problems/kth-smallest-element-in-a-bst/
// 题意：返回二叉搜索树中按值升序排列后的第 k 小节点值，k 从 1 开始。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package tree;

import java.util.ArrayDeque;
import java.util.Queue;

public class P0230 {
    public int kthSmallest(TreeNode root, int k) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给定一个二叉搜索树的根节点 root」…
    // 官方示例
    //   输入：root = [3,1,4,null,2], k = 1
    //   输出：1

    // 本地示例的预期输出：1
    public static void main(String[] args) {
        System.out.println(new P0230().kthSmallest(tree(3, 1, 4, null, 2), 1));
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
