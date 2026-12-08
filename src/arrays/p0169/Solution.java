package arrays.p0169;

/** 169. 多数元素 */
public class Solution {
    public int majorityElement(int[] nums) {
        int candidate = 0;
        int votes = 0;
        for (int num : nums) {
            if (votes == 0) {
                candidate = num;
            }
            votes += num == candidate ? 1 : -1;
        }
        return candidate;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().majorityElement(new int[]{2, 2, 1, 1, 1, 2, 2}));
    }
}
