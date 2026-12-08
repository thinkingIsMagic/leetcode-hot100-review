// 49. 字母异位词分组 · 中等
// 力扣原文：https://leetcode.cn/problems/group-anagrams/
// 题意：将字符串列表分组，每组字符串的字母和各字母出现次数都一致。组的顺序不限。
// 思路（线索 → 暴力 → 优化 → 手推）：
// 边界与复杂度：
package arrays;

import java.util.List;

public class P0049 {
    public List<List<String>> groupAnagrams(String[] strs) {
        // TODO 自己实现。
        throw new UnsupportedOperationException("请先完成题目方法");
    }

    // 原文摘录：「给你一个字符串数组」…
    // 官方示例
    //   输入：strs = ["eat", "tea", "tan", "ate", "nat", "bat"]
    //   输出：[["bat"],["nat","tan"],["ate","eat","tea"]]

    // 本地示例的预期输出：[[eat, tea, ate], [tan, nat], [bat]]
    public static void main(String[] args) {
        System.out.println(new P0049().groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"}));
    }
}
