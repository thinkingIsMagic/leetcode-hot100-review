# 贪心

给出每一步维护的最远边界、历史最小值或可安全切分的位置，并解释为何当前决策可行。

[返回目录](../README.md)

<a name="p0121"></a>
## 121. 买卖股票的最佳时机 · 简单

- **识别线索**　只可买入和卖出各一次，买入时间必须早于卖出。
- **解题思路**　把当前日当卖出日，用此前最低买价算利润。顺扫维护最低价和已观察到的最大利润。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(1)

```text
输入  prices = [7, 1, 5, 3, 6, 4]
输出  5
```

[Java 题解与 main](../src/greedy/p0121/Solution.java) · [力扣题目](https://leetcode.cn/problems/best-time-to-buy-and-sell-stock/)

<a name="p0055"></a>
## 55. 跳跃游戏 · 中等

- **识别线索**　每个位置给出最大跳跃长度，只问终点能否抵达。
- **解题思路**　顺扫可达位置，维护能覆盖的最远下标。一旦当前下标超出覆盖则无法继续，覆盖到末端则成功。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(1)

```text
输入  nums = [3, 2, 1, 0, 4]
输出  false
```

[Java 题解与 main](../src/greedy/p0055/Solution.java) · [力扣题目](https://leetcode.cn/problems/jump-game/)

<a name="p0045"></a>
## 45. 跳跃游戏 II · 中等

- **识别线索**　保证能跳到终点，要求最少跳跃次数。
- **解题思路**　把当前跳数能覆盖到的末端视为一层边界，顺扫收集下一层最远下标。触到本层末端就用一次跳跃扩到下一层。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(1)

```text
输入  nums = [2, 3, 1, 1, 4]
输出  2
```

[Java 题解与 main](../src/greedy/p0045/Solution.java) · [力扣题目](https://leetcode.cn/problems/jump-game-ii/)

<a name="p0763"></a>
## 763. 划分字母区间 · 中等

- **识别线索**　同一字母只能出现在一个片段里，要求切出的片段最多。
- **解题思路**　预记每个字母最后位置。扫描时扩大片段右界，当前索引触到右界时，已见字母都不会跨过它，立即切分。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(26)

```text
输入  s = "ababcbacadefegdehijhklij"
输出  [9, 7, 8]
```

[Java 题解与 main](../src/greedy/p0763/Solution.java) · [力扣题目](https://leetcode.cn/problems/partition-labels/)
