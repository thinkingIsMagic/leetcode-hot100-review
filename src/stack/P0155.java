/*
 * 155. 最小栈 · 中等
 * 力扣原文与完整约束：https://leetcode.cn/problems/min-stack/
 *
 * 原文摘录：「设计一个支持 push」…
 * 题意：实现栈的压入、弹出、读取栈顶和获取最小元素。各个操作都要求常数时间。
 *
 * 官方示例
 *   输入：["MinStack","push","push","push","getMin","pop","top","getMin"]
 *         [[],[-2],[0],[-3],[],[],[],[]]
 *   输出：[null,null,null,null,-3,null,0,-2]
 *
 * 1. 读题：输入是什么？求什么？哪些约束会影响解法？
 *    输入与目标：____________________________________
 *    关键约束和识别线索：____________________________
 *
 * 2. 先想最直接的做法。它重复算了什么，或者慢在哪里？
 *    暴力解与瓶颈：__________________________________
 *
 * 3. 从瓶颈找优化。可拆小问题、复用结果、缩小范围，还是能证明局部选择成立？
 *    我选择的做法：__________________________________
 *    为什么可行：____________________________________
 *
 * 4. 选一个小输入手推 2 至 3 步，记下中间状态。
 *    第 1 步：_______________________________________
 *    第 2 步：_______________________________________
 *    第 3 步：_______________________________________
 *
 * 5. 写代码前确定框架和边界，写完再记录复杂度。
 *    框架与边界用例：________________________________
 *    时间：__________________  空间：________________
 */
package stack;

import java.util.List;

public class P0155 {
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

class MinStack {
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
