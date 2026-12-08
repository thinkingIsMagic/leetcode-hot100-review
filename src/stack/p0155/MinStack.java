package stack.p0155;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/** 155. 最小栈 */
public class MinStack {
    private final Deque<Integer> values = new ArrayDeque<>();
    private final Deque<Integer> mins = new ArrayDeque<>();

    public MinStack() {
    }

    public void push(int value) {
        values.push(value);
        mins.push(mins.isEmpty() ? value : Math.min(value, mins.peek()));
    }

    public void pop() {
        values.pop();
        mins.pop();
    }

    public int top() {
        return values.peek();
    }

    public int getMin() {
        return mins.peek();
    }

    // 本地示例与构造方法。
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
