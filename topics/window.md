# 滑动窗口

连续片段是入口。固定长度看频次或单调队列，可变长度要说清何时扩张和收缩。

[返回目录](../README.md)

<a name="p0003"></a>
## 3. 无重复字符的最长子串 · 中等

- **识别线索**　求最长连续子串，窗口中不能有重复字符。
- **解题思路**　记录各字符上次出现的位置。当右端字符重复时，把左端直接跳到旧位置之后，并确保左端永不回退。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(min(n, Σ))，Σ 为字符集大小

```text
输入  s = "abba"
输出  2
```

[Java 题解与 main](../src/window/p0003/Solution.java) · [力扣题目](https://leetcode.cn/problems/longest-substring-without-repeating-characters/)

<a name="p0438"></a>
## 438. 找到字符串中所有字母异位词 · 中等

- **识别线索**　找全部异位词起点，匹配子串长度固定为 p 的长度。
- **解题思路**　维护长度固定的窗口字符频次，入一个字符就删掉越界的字符。长度达标时对比两个 26 项频次数组。
- **时间复杂度**　O(26·n+m)，固定字母表下为 O(n+m)
- **额外空间复杂度**　O(26)

```text
输入  s = "cbaebabacd", p = "abc"
输出  [0, 6]
```

[Java 题解与 main](../src/window/p0438/Solution.java) · [力扣题目](https://leetcode.cn/problems/find-all-anagrams-in-a-string/)

<a name="p0239"></a>
## 239. 滑动窗口最大值 · 困难

- **识别线索**　每个长度为 k 的窗口都要求最大值。
- **解题思路**　用下标队列保持对应值单调递减。先删过期的队首，再从队尾淘汰不比新元素大的下标。队首始终是窗口最大值。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(k)

```text
输入  nums = [1, 3, -1, -3, 5, 3, 6, 7], k = 3
输出  [3, 3, 5, 5, 6, 7]
```

[Java 题解与 main](../src/window/p0239/Solution.java) · [力扣题目](https://leetcode.cn/problems/sliding-window-maximum/)

<a name="p0076"></a>
## 76. 最小覆盖子串 · 困难

- **识别线索**　找包含目标全部字符的最短连续子串，重复字符也要满足次数。
- **解题思路**　用 need 存剩余需求，missing 统计尚缺的字符总数。右端扩张到 missing 为 0 后不断收左端并记录答案，直到再次缺字符。
- **时间复杂度**　O(n+m)
- **额外空间复杂度**　O(128)，题目输入为英文字母

```text
输入  s = "ADOBECODEBANC", t = "ABC"
输出  BANC
```

[Java 题解与 main](../src/window/p0076/Solution.java) · [力扣题目](https://leetcode.cn/problems/minimum-window-substring/)
