package dp.p0062;

import java.util.Arrays;

/** 62. 不同路径 */
public class Solution {
    public int uniquePaths(int m, int n) {
        int width = Math.min(m, n);
        int height = Math.max(m, n);
        int[] paths = new int[width];
        Arrays.fill(paths, 1);
        for (int row = 1; row < height; row++) {
            for (int col = 1; col < width; col++) {
                paths[col] += paths[col - 1];
            }
        }
        return paths[width - 1];
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().uniquePaths(3, 7));
    }
}
