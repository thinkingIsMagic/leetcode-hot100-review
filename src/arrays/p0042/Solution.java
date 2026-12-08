package arrays.p0042;

/** 42. 接雨水 */
public class Solution {
    public int trap(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int leftMax = 0;
        int rightMax = 0;
        int water = 0;
        while (left <= right) {
            if (leftMax <= rightMax) {
                leftMax = Math.max(leftMax, height[left]);
                water += leftMax - height[left++];
            } else {
                rightMax = Math.max(rightMax, height[right]);
                water += rightMax - height[right--];
            }
        }
        return water;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().trap(new int[]{4, 2, 0, 3, 2, 5}));
    }
}
