package backtrack.p0078;

import java.util.ArrayList;
import java.util.List;

/** 78. 子集 */
public class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> answer = new ArrayList<>();
        choose(nums, 0, new ArrayList<>(), answer);
        return answer;
    }

    private void choose(int[] nums, int start, List<Integer> path, List<List<Integer>> answer) {
        answer.add(new ArrayList<>(path));
        for (int i = start; i < nums.length; i++) {
            path.add(nums[i]);
            choose(nums, i + 1, path, answer);
            path.remove(path.size() - 1);
        }
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().subsets(new int[]{1, 2}));
    }
}
