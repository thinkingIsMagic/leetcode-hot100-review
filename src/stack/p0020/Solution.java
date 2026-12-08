package stack.p0020;

import java.util.ArrayDeque;
import java.util.Deque;

/** 20. 有效的括号 */
public class Solution {
    public boolean isValid(String s) {
        Deque<Character> expected = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            switch (ch) {
                case '(' -> expected.push(')');
                case '[' -> expected.push(']');
                case '{' -> expected.push('}');
                default -> {
                    if (expected.isEmpty() || expected.pop() != ch) {
                        return false;
                    }
                }
            }
        }
        return expected.isEmpty();
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().isValid("()[]{}"));
    }
}
