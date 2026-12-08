package heap.p0215;

import java.util.PriorityQueue;

/** 215. 数组中的第K个最大元素 */
public class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> top = new PriorityQueue<>();
        for (int num : nums) {
            if (top.size() < k) {
                top.add(num);
            } else if (num > top.peek()) {
                top.remove();
                top.add(num);
            }
        }
        return top.element();
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().findKthLargest(new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4));
    }
}
