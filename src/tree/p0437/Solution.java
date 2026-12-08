package tree.p0437;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

/** 437. 路径总和 III */
public class Solution {
    public int pathSum(TreeNode root, int targetSum) {
        Map<Long, Integer> prefixes = new HashMap<>();
        prefixes.put(0L, 1);
        return count(root, 0, targetSum, prefixes);
    }

    private int count(TreeNode node, long sum, int target, Map<Long, Integer> prefixes) {
        if (node == null) {
            return 0;
        }
        sum += node.val;
        int result = prefixes.getOrDefault(sum - target, 0);
        prefixes.merge(sum, 1, Integer::sum);
        result += count(node.left, sum, target, prefixes);
        result += count(node.right, sum, target, prefixes);
        int remaining = prefixes.get(sum) - 1;
        if (remaining == 0) {
            prefixes.remove(sum);
        } else {
            prefixes.put(sum, remaining);
        }
        return result;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        TreeNode root = tree(10, 5, -3, 3, 2, null, 11, 3, -2, null, 1);
        System.out.println(new Solution().pathSum(root, 8));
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
