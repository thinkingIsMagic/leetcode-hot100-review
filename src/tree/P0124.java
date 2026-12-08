/*
 * 124. 二叉树中的最大路径和 · 困难
 * 力扣原文与完整约束：https://leetcode.cn/problems/binary-tree-maximum-path-sum/
 *
 * 原文摘录：「二叉树中的 路径 被定义为一条节点序列」…
 * 题意：在非空二叉树中选择一条不重复经过节点的非空路径，使节点值之和最大。路径可以不经过根。
 *
 * 官方示例
 *   输入：root = [1,2,3]
 *   输出：6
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

import java.util.ArrayDeque;
import java.util.Queue;

public class P0124 {
    public int maxPathSum(TreeNode root) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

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
