package backtrack.p0017;

import java.util.ArrayList;
import java.util.List;

/** 17. 电话号码的字母组合 */
public class Solution {
    private static final String[] LETTERS = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    public List<String> letterCombinations(String digits) {
        List<String> answer = new ArrayList<>();
        if (!digits.isEmpty()) {
            build(digits, 0, new char[digits.length()], answer);
        }
        return answer;
    }

    private void build(String digits, int index, char[] path, List<String> answer) {
        if (index == digits.length()) {
            answer.add(new String(path));
            return;
        }
        String letters = LETTERS[digits.charAt(index) - '0'];
        for (int i = 0; i < letters.length(); i++) {
            path[index] = letters.charAt(i);
            build(digits, index + 1, path, answer);
        }
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().letterCombinations("23"));
    }
}
