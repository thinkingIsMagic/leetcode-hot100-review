package dp.p0118;

import java.util.ArrayList;
import java.util.List;

/** 118. 杨辉三角 */
public class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();
        for (int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>(i + 1);
            row.add(1);
            if (i > 0) {
                List<Integer> previous = triangle.get(i - 1);
                for (int j = 1; j < i; j++) {
                    row.add(previous.get(j - 1) + previous.get(j));
                }
                row.add(1);
            }
            triangle.add(row);
        }
        return triangle;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().generate(5));
    }
}
