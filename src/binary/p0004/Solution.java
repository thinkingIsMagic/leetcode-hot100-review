package binary.p0004;

/** 4. 寻找两个正序数组的中位数 */
public class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }
        int m = nums1.length;
        int n = nums2.length;
        int leftSize = (m + n + 1) / 2;
        int low = 0;
        int high = m;
        while (low <= high) {
            int i = low + (high - low) / 2;
            int j = leftSize - i;
            int aLeft = i == 0 ? Integer.MIN_VALUE : nums1[i - 1];
            int aRight = i == m ? Integer.MAX_VALUE : nums1[i];
            int bLeft = j == 0 ? Integer.MIN_VALUE : nums2[j - 1];
            int bRight = j == n ? Integer.MAX_VALUE : nums2[j];
            if (aLeft > bRight) {
                high = i - 1;
            } else if (bLeft > aRight) {
                low = i + 1;
            } else {
                int leftMax = Math.max(aLeft, bLeft);
                if ((m + n) % 2 == 1) {
                    return leftMax;
                }
                int rightMin = Math.min(aRight, bRight);
                return ((long) leftMax + rightMin) / 2.0;
            }
        }
        throw new IllegalArgumentException("Both arrays must be sorted");
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().findMedianSortedArrays(new int[]{1, 2}, new int[]{3, 4}));
    }
}
