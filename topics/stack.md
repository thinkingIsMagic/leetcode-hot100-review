# 栈

嵌套关系用普通栈，找最近的更大或更小元素用单调栈。说清每次弹出时能结算什么。

[返回目录](../README.md)

<a name="p0020"></a>
## 20. 有效的括号 · 简单

- **识别线索**　括号有多种类型，必须按正确的嵌套顺序匹配。
- **解题思路**　遇到左括号就把期待的右括号入栈。遇到右括号就与栈顶比较并弹出，扫描完要求栈为空。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(n)

```text
输入  s = "()[]{}"
输出  true
```

[Java 题解与 main](../src/stack/p0020/Solution.java) · [力扣题目](https://leetcode.cn/problems/valid-parentheses/)

<a name="p0155"></a>
## 155. 最小栈 · 中等

- **识别线索**　栈除了常规操作，还要求常数时间读取最小值。
- **解题思路**　两个栈同步压入当前值和截至当前层的最小值，弹栈时同步弹出。同一个最小值出现多次时也能正确回退。
- **时间复杂度**　每个操作 O(1)
- **额外空间复杂度**　O(n)，n 为当前元素数

```text
输入  push(-2), push(0), push(-3), getMin(), pop(), top(), getMin()
输出  [-3, 0, -2]
```

[Java 题解与 main](../src/stack/p0155/MinStack.java) · [力扣题目](https://leetcode.cn/problems/min-stack/)

<a name="p0394"></a>
## 394. 字符串解码 · 中等

- **识别线索**　重复形式为 k[内容]，允许多位数字与多层嵌套。
- **解题思路**　遇到左括号时保存当前前缀与重复次数，开始新层。右括号时把完成的子串重复接到前缀，再恢复上一层。
- **时间复杂度**　O(n+B)，B 为各层实际写入的字符总数
- **额外空间复杂度**　O(n+L)，L 为解码结果长度

```text
输入  s = "3[a2[c]]"
输出  accaccacc
```

[Java 题解与 main](../src/stack/p0394/Solution.java) · [力扣题目](https://leetcode.cn/problems/decode-string/)

<a name="p0739"></a>
## 739. 每日温度 · 中等

- **识别线索**　问每一天还要等几天才遇到严格更高的温度。
- **解题思路**　栈里保存尚未结算的下标，对应温度从栈底到栈顶单调不增。今天更暖时弹出较冷下标，用下标差结算。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(n)

```text
输入  temperatures = [73, 74, 75, 71, 69, 72, 76, 73]
输出  [1, 1, 4, 2, 1, 1, 0, 0]
```

[Java 题解与 main](../src/stack/p0739/Solution.java) · [力扣题目](https://leetcode.cn/problems/daily-temperatures/)

<a name="p0084"></a>
## 84. 柱状图中最大的矩形 · 困难

- **识别线索**　柱状图矩形由范围内最矮的柱子决定。
- **解题思路**　单调栈保存待结算柱子。遇到较矮柱时弹出更高柱，当前下标和弹出后栈顶限定其最大宽度，尾部补一个哨兵清栈。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(n)

```text
输入  heights = [2, 1, 5, 6, 2, 3]
输出  10
```

[Java 题解与 main](../src/stack/p0084/Solution.java) · [力扣题目](https://leetcode.cn/problems/largest-rectangle-in-histogram/)
