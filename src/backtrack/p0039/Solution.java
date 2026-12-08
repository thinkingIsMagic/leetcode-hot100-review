package backtrack.p0039;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** 39. 组合总和 */
public class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> answer = new ArrayList<>();
        choose(candidates, 0, target, new ArrayList<>(), answer);
        return answer;
    }

    private void choose(int[] nums, int start, int remaining,
                        List<Integer> path, List<List<Integer>> answer) {
        if (remaining == 0) {
            answer.add(new ArrayList<>(path));
            return;
        }
        for (int i = start; i < nums.length && nums[i] <= remaining; i++) {
            path.add(nums[i]);
            choose(nums, i, remaining - nums[i], path, answer);
            path.remove(path.size() - 1);
        }
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().combinationSum(new int[]{2, 3, 6, 7}, 7));
    }
}
