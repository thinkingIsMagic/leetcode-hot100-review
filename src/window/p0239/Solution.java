package window.p0239;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/** 239. 滑动窗口最大值 */
public class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> candidates = new ArrayDeque<>();
        int[] answer = new int[nums.length - k + 1];
        for (int i = 0; i < nums.length; i++) {
            while (!candidates.isEmpty() && candidates.peekFirst() <= i - k) {
                candidates.removeFirst();
            }
            while (!candidates.isEmpty() && nums[candidates.peekLast()] <= nums[i]) {
                candidates.removeLast();
            }
            candidates.addLast(i);
            if (i >= k - 1) {
                answer[i - k + 1] = nums[candidates.peekFirst()];
            }
        }
        return answer;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(Arrays.toString(new Solution().maxSlidingWindow(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3)));
    }
}
