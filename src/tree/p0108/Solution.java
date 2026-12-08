package tree.p0108;

import java.util.ArrayList;
import java.util.List;

/** 108. 将有序数组转换为二叉搜索树 */
public class Solution {
    public TreeNode sortedArrayToBST(int[] nums) {
        return build(nums, 0, nums.length);
    }

    private TreeNode build(int[] nums, int left, int right) {
        if (left == right) {
            return null;
        }
        int mid = left + (right - left) / 2;
        TreeNode root = new TreeNode(nums[mid]);
        root.left = build(nums, left, mid);
        root.right = build(nums, mid + 1, right);
        return root;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(treeValues(new Solution().sortedArrayToBST(new int[]{-10, -3, 0, 5, 9})));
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
