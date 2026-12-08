// 108. 将有序数组转换为二叉搜索树 · 简单
// 力扣原文：https://leetcode.cn/problems/convert-sorted-array-to-binary-search-tree/
// 题意：将严格递增的整数数组转换成一棵高度平衡的二叉搜索树，任意合法树均可。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package tree;

import java.util.ArrayList;
import java.util.List;

public class P0108 {
    public TreeNode sortedArrayToBST(int[] nums) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给你一个整数数组 nums」…
    // 官方示例
    //   输入：nums = [-10,-3,0,5,9]
    //   输出：[0,-3,9,-10,null,5]

    // 本地示例的预期输出：[0, -3, 9, -10, null, 5]
    public static void main(String[] args) {
        System.out.println(treeValues(new P0108().sortedArrayToBST(new int[]{-10, -3, 0, 5, 9})));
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
