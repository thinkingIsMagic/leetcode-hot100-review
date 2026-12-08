// 75. 颜色分类 · 中等
// 力扣原文：https://leetcode.cn/problems/sort-colors/
// 题意：数组只含 0、1、2，原地按颜色编号升序排列。题目禁止调用排序库，进阶要求一趟扫描和常数额外空间。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package arrays;

import java.util.Arrays;

public class P0075 {
    public void sortColors(int[] nums) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给定一个包含红色、白色和蓝色、共 n 个元素」…
    // 官方示例
    //   输入：nums = [2,0,2,1,1,0]
    //   输出：[0,0,1,1,2,2]

    // 本地示例的预期输出：[0, 0, 1, 1, 2, 2]
    public static void main(String[] args) {
        int[] nums = {2, 0, 2, 1, 1, 0};
        new P0075().sortColors(nums);
        System.out.println(Arrays.toString(nums));
    }
}
