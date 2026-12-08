package stack.p0084;

import java.util.ArrayDeque;
import java.util.Deque;

/** 84. 柱状图中最大的矩形 */
public class Solution {
    public int largestRectangleArea(int[] heights) {
        Deque<Integer> increasing = new ArrayDeque<>();
        int best = 0;
        for (int i = 0; i <= heights.length; i++) {
            int height = i == heights.length ? -1 : heights[i];
            while (!increasing.isEmpty() && heights[increasing.peek()] > height) {
                int bar = increasing.pop();
                int left = increasing.isEmpty() ? -1 : increasing.peek();
                best = Math.max(best, heights[bar] * (i - left - 1));
            }
            if (i < heights.length) {
                increasing.push(i);
            }
        }
        return best;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().largestRectangleArea(new int[]{2, 1, 5, 6, 2, 3}));
    }
}
