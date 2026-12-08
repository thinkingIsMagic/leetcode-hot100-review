package stack.p0394;

import java.util.ArrayDeque;
import java.util.Deque;

/** 394. 字符串解码 */
public class Solution {
    public String decodeString(String s) {
        Deque<Integer> counts = new ArrayDeque<>();
        Deque<StringBuilder> prefixes = new ArrayDeque<>();
        StringBuilder current = new StringBuilder();
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= '0' && ch <= '9') {
                count = count * 10 + ch - '0';
            } else if (ch == '[') {
                counts.push(count);
                prefixes.push(current);
                current = new StringBuilder();
                count = 0;
            } else if (ch == ']') {
                StringBuilder prefix = prefixes.pop();
                int repeat = counts.pop();
                for (int j = 0; j < repeat; j++) {
                    prefix.append(current);
                }
                current = prefix;
            } else {
                current.append(ch);
            }
        }
        return current.toString();
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().decodeString("3[a2[c]]"));
    }
}
