package stack.p0739;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/** 739. 每日温度 */
public class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Deque<Integer> pending = new ArrayDeque<>();
        int[] answer = new int[temperatures.length];
        for (int i = 0; i < temperatures.length; i++) {
            while (!pending.isEmpty() && temperatures[pending.peek()] < temperatures[i]) {
                int earlier = pending.pop();
                answer[earlier] = i - earlier;
            }
            pending.push(i);
        }
        return answer;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(Arrays.toString(new Solution().dailyTemperatures(new int[]{73, 74, 75, 71, 69, 72, 76, 73})));
    }
}
