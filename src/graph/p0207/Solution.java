package graph.p0207;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/** 207. 课程表 */
public class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> next = new ArrayList<>(numCourses);
        int[] indegree = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            next.add(new ArrayList<>());
        }
        for (int[] pair : prerequisites) {
            next.get(pair[1]).add(pair[0]);
            indegree[pair[0]]++;
        }
        Queue<Integer> ready = new ArrayDeque<>();
        for (int course = 0; course < numCourses; course++) {
            if (indegree[course] == 0) {
                ready.add(course);
            }
        }
        int completed = 0;
        while (!ready.isEmpty()) {
            int course = ready.remove();
            completed++;
            for (int later : next.get(course)) {
                if (--indegree[later] == 0) {
                    ready.add(later);
                }
            }
        }
        return completed == numCourses;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().canFinish(2, new int[][]{{1, 0}, {0, 1}}));
    }
}
