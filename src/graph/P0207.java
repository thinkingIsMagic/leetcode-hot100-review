// 207. 课程表 · 中等
// 力扣原文：https://leetcode.cn/problems/course-schedule/
// 题意：给定课程数量和先修关系，判断能否完成全部课程。关系 [a,b] 表示修 a 前须先修 b。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package graph;

public class P0207 {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「你这个学期必须选修 numCourses 门」…
    // 官方示例
    //   输入：numCourses = 2, prerequisites = [[1,0]]
    //   输出：true

    // 本地示例的预期输出：false
    public static void main(String[] args) {
        System.out.println(new P0207().canFinish(2, new int[][]{{1, 0}, {0, 1}}));
    }
}
