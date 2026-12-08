/*
 * 105. 从前序与中序遍历序列构造二叉树 · 中等
 * 力扣原文与完整约束：https://leetcode.cn/problems/construct-binary-tree-from-preorder-and-inorder-traversal/
 *
 * 原文摘录：「给定两个整数数组 preorder 和」…
 * 题意：根据节点值互异的二叉树的前序和中序遍历结果，还原整棵树并返回根节点。
 *
 * 官方示例
 *   输入：preorder = [3,9,20,15,7], inorder = [9,3,15,20,7]
 *   输出：[3,9,20,null,null,15,7]
 *
 * 1. 读题：输入是什么？求什么？哪些约束会影响解法？
 *    输入与目标：____________________________________
 *    关键约束和识别线索：____________________________
 *
 * 2. 先想最直接的做法。它重复算了什么，或者慢在哪里？
 *    暴力解与瓶颈：__________________________________
 *
 * 3. 从瓶颈找优化。可拆小问题、复用结果、缩小范围，还是能证明局部选择成立？
 *    我选择的做法：__________________________________
 *    为什么可行：____________________________________
 *
 * 4. 选一个小输入手推 2 至 3 步，记下中间状态。
 *    第 1 步：_______________________________________
 *    第 2 步：_______________________________________
 *    第 3 步：_______________________________________
 *
 * 5. 写代码前确定框架和边界，写完再记录复杂度。
 *    框架与边界用例：________________________________
 *    时间：__________________  空间：________________
 */
package tree;

import java.util.ArrayList;
import java.util.List;

public class P0105 {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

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
