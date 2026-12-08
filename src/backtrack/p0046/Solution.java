package backtrack.p0046;

import java.util.ArrayList;
import java.util.List;

/** 46. 全排列 */
public class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> answer = new ArrayList<>();
        choose(nums, new boolean[nums.length], new ArrayList<>(), answer);
        return answer;
    }

    private void choose(int[] nums, boolean[] used, List<Integer> path, List<List<Integer>> answer) {
        if (path.size() == nums.length) {
            answer.add(new ArrayList<>(path));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) {
                continue;
            }
            used[i] = true;
            path.add(nums[i]);
            choose(nums, used, path, answer);
            path.remove(path.size() - 1);
            used[i] = false;
        }
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().permute(new int[]{1, 2, 3}));
    }
}
