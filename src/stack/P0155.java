// 155. 最小栈 · 中等
// 力扣原文：https://leetcode.cn/problems/min-stack/
// 题意：实现栈的压入、弹出、读取栈顶和获取最小元素。各个操作都要求常数时间。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package stack;

import java.util.List;

public class P0155 {
    static class MinStack {
        public MinStack() {
            // TODO 自己实现。
            throw new UnsupportedOperationException("请先完成题目方法");
        }

        public void push(int value) {
            // TODO 自己实现。
            throw new UnsupportedOperationException("请先完成题目方法");
        }

        public void pop() {
            // TODO 自己实现。
            throw new UnsupportedOperationException("请先完成题目方法");
        }

        public int top() {
            // TODO 自己实现。
            throw new UnsupportedOperationException("请先完成题目方法");
        }

        public int getMin() {
            // TODO 自己实现。
            throw new UnsupportedOperationException("请先完成题目方法");
        }
    }

    // 原文摘录：「设计一个支持 push」…
    // 官方示例
    //   输入：["MinStack","push","push","push","getMin","pop","top","getMin"]
    //         [[],[-2],[0],[-3],[],[],[],[]]
    //   输出：[null,null,null,null,-3,null,0,-2]

    // 本地示例的预期输出：[-3, 0, -2]
    public static void main(String[] args) {
        MinStack stack = new MinStack();
        stack.push(-2);
        stack.push(0);
        stack.push(-3);
        int firstMin = stack.getMin();
        stack.pop();
        System.out.println(List.of(firstMin, stack.top(), stack.getMin()));
    }
}
