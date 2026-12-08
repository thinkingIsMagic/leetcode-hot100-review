# 动态规划

先给状态一句完整定义，再写转移、初值和遍历方向。压缩空间时保住仍需读取的旧状态。

[返回目录](../README.md)

<a name="p0053"></a>
## 53. 最大子数组和 · 中等

- **识别线索**　找和最大的非空连续子数组，允许全负数。
- **解题思路**　定义 end 为必须以当前元素结尾的最大和，只需比较从当前重新开始和接到上一段。全局答案取所有 end 的最大值。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(1)

```text
输入  nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4]
输出  6
```

[Java 题解与 main](../src/dp/p0053/Solution.java) · [力扣题目](https://leetcode.cn/problems/maximum-subarray/)

<a name="p0070"></a>
## 70. 爬楼梯 · 简单

- **识别线索**　每次爬 1 或 2 级，统计走到第 n 级的方案数。
- **解题思路**　到当前级的最后一步只有两种，方案数是前两级之和。用两个变量滚动维护。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(1)

```text
输入  n = 5
输出  8
```

[Java 题解与 main](../src/dp/p0070/Solution.java) · [力扣题目](https://leetcode.cn/problems/climbing-stairs/)

<a name="p0118"></a>
## 118. 杨辉三角 · 简单

- **识别线索**　逐行生成三角形，每项来自上一行相邻两项之和。
- **解题思路**　每行首末是 1，内部第 j 项取上一行的第 j−1 与 j 项。已生成的上一行直接从结果读。
- **时间复杂度**　O(r²)，r 为行数
- **额外空间复杂度**　O(1)，使用输出行存储

```text
输入  numRows = 5
输出  [[1], [1, 1], [1, 2, 1], [1, 3, 3, 1], [1, 4, 6, 4, 1]]
```

[Java 题解与 main](../src/dp/p0118/Solution.java) · [力扣题目](https://leetcode.cn/problems/pascals-triangle/)

<a name="p0198"></a>
## 198. 打家劫舍 · 中等

- **识别线索**　选数求和最大，但相邻房屋不能同时选。
- **解题思路**　当前前缀最优等于跳过当前房屋的前一状态，或选当前房屋加前两步状态，两者取大。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(1)

```text
输入  nums = [2, 7, 9, 3, 1]
输出  12
```

[Java 题解与 main](../src/dp/p0198/Solution.java) · [力扣题目](https://leetcode.cn/problems/house-robber/)

<a name="p0279"></a>
## 279. 完全平方数 · 中等

- **识别线索**　把 n 拆成最少数量的完全平方数，每种可以复用。
- **解题思路**　从 0 向 n 填 dp。对每个金额尝试最后加上的平方数，取 1 + 较小金额最优值中的最小。
- **时间复杂度**　O(n√n)
- **额外空间复杂度**　O(n)

```text
输入  n = 12
输出  3
```

[Java 题解与 main](../src/dp/p0279/Solution.java) · [力扣题目](https://leetcode.cn/problems/perfect-squares/)

<a name="p0322"></a>
## 322. 零钱兑换 · 中等

- **识别线索**　面额可无限使用，凑够指定金额的硬币数量最少。
- **解题思路**　用 amount+1 标记不可达，金额 0 需 0 枚。对每个金额枚举最后一枚硬币，拿较小金额的最优方案转移。
- **时间复杂度**　O(A·k)，A 为金额，k 为面额数
- **额外空间复杂度**　O(A)

```text
输入  coins = [1, 2, 5], amount = 11
输出  3
```

[Java 题解与 main](../src/dp/p0322/Solution.java) · [力扣题目](https://leetcode.cn/problems/coin-change/)

<a name="p0139"></a>
## 139. 单词拆分 · 中等

- **识别线索**　字符串能否完全由字典里的词拼接，每词可多次用。
- **解题思路**　用布尔数组标记可拆出的前缀长度。仅从可达位置出发，匹配词典里的词并标记新终点，最终看整个长度是否可达。
- **时间复杂度**　O(n·S)，S 为词典总字符数
- **额外空间复杂度**　O(n)

```text
输入  s = "leetcode", wordDict = ["leet", "code"]
输出  true
```

[Java 题解与 main](../src/dp/p0139/Solution.java) · [力扣题目](https://leetcode.cn/problems/word-break/)

<a name="p0300"></a>
## 300. 最长递增子序列 · 中等

- **识别线索**　找严格递增的最长子序列，所选元素可不相邻。
- **解题思路**　tails[i] 存长度 i+1 的递增子序列最小末尾。每个数二分替换第一个 ≥ 它的末尾，不存在就扩展长度。
- **时间复杂度**　O(n log n)
- **额外空间复杂度**　O(n)

```text
输入  nums = [10, 9, 2, 5, 3, 7, 101, 18]
输出  4
```

[Java 题解与 main](../src/dp/p0300/Solution.java) · [力扣题目](https://leetcode.cn/problems/longest-increasing-subsequence/)

<a name="p0152"></a>
## 152. 乘积最大子数组 · 中等

- **识别线索**　求连续子数组的最大乘积，负数乘负数可把最小值变最大。
- **解题思路**　同时维护以当前位置结尾的最大与最小乘积。下一个值分别乘它们，再和单独从新值开始的情形一起比较。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(1)

```text
输入  nums = [-2, 3, -4]
输出  24
```

[Java 题解与 main](../src/dp/p0152/Solution.java) · [力扣题目](https://leetcode.cn/problems/maximum-product-subarray/)

<a name="p0416"></a>
## 416. 分割等和子集 · 中等

- **识别线索**　正整数能否等分成两个和相同的集合，每项只能用一次。
- **解题思路**　总和为奇数时直接失败，否则做容量为一半的 0/1 背包。每处理一个值就倒序更新容量，避免同轮重复拿到该值。
- **时间复杂度**　O(n·T)，T 为总和一半
- **额外空间复杂度**　O(T)

```text
输入  nums = [1, 5, 11, 5]
输出  true
```

[Java 题解与 main](../src/dp/p0416/Solution.java) · [力扣题目](https://leetcode.cn/problems/partition-equal-subset-sum/)

<a name="p0032"></a>
## 32. 最长有效括号 · 困难

- **识别线索**　只有圆括号，求最长的连续合法括号子串。
- **解题思路**　dp[i] 是以 i 结尾的最长合法长度。若 s[i] 为右括号，跳过前一段合法后缀，查看前面是否有左括号，能配对再拼上左侧合法段。
- **时间复杂度**　O(n)
- **额外空间复杂度**　O(n)

```text
输入  s = ")()())"
输出  4
```

[Java 题解与 main](../src/dp/p0032/Solution.java) · [力扣题目](https://leetcode.cn/problems/longest-valid-parentheses/)

<a name="p0062"></a>
## 62. 不同路径 · 中等

- **识别线索**　从左上到右下，只能向右或向下，统计不同路径数。
- **解题思路**　每格是上方和左方到达方式之和。一维数组从左向右滚动，旧值来自上方，刚更新的左邻值来自左方。
- **时间复杂度**　O(m·n)
- **额外空间复杂度**　O(min(m,n))

```text
输入  m = 3, n = 7
输出  28
```

[Java 题解与 main](../src/dp/p0062/Solution.java) · [力扣题目](https://leetcode.cn/problems/unique-paths/)

<a name="p0064"></a>
## 64. 最小路径和 · 中等

- **识别线索**　从左上到右下只向右或向下，最小化经过格子的权值和。
- **解题思路**　首行首列单向累加，内部取上与左较小成本再加当前值。一维数组原地更新当前行。
- **时间复杂度**　O(m·n)
- **额外空间复杂度**　O(n)，n 为列数

```text
输入  grid = [[1, 3, 1], [1, 5, 1], [4, 2, 1]]
输出  7
```

[Java 题解与 main](../src/dp/p0064/Solution.java) · [力扣题目](https://leetcode.cn/problems/minimum-path-sum/)

<a name="p0005"></a>
## 5. 最长回文子串 · 中等

- **识别线索**　求最长回文子串，必须连续，区间两端字符需要相同。
- **解题思路**　用 dp[left][right] 记录区间是否回文。两端相同且内部回文时当前区间成立，长度 1、2 单独处理。按右端点递增填表，让内部区间先算好，并记录最长。
- **时间复杂度**　O(n²)
- **额外空间复杂度**　O(n²)

```text
输入  s = "cbbd"
输出  bb
```

[Java 题解与 main](../src/dp/p0005/Solution.java) · [力扣题目](https://leetcode.cn/problems/longest-palindromic-substring/)

<a name="p1143"></a>
## 1143. 最长公共子序列 · 中等

- **识别线索**　两个字符串求公共子序列的最大长度，字符可跳过。
- **解题思路**　用两个前缀长度建状态。尾字符相同取左上加一，否则取上和左较大值。滚动时暂存旧左上。
- **时间复杂度**　O(m·n)
- **额外空间复杂度**　O(min(m,n))

```text
输入  text1 = "abcde", text2 = "ace"
输出  3
```

[Java 题解与 main](../src/dp/p1143/Solution.java) · [力扣题目](https://leetcode.cn/problems/longest-common-subsequence/)

<a name="p0072"></a>
## 72. 编辑距离 · 中等

- **识别线索**　两个字符串间允许插入、删除、替换，最小化操作次数。
- **解题思路**　用前缀距离。相同末字符沿左上状态，否则在插入、删除、替换的三个邻接状态中取小加一。空前缀的距离就是另一侧长度。
- **时间复杂度**　O(m·n+m+n)
- **额外空间复杂度**　O(min(m,n))

```text
输入  word1 = "horse", word2 = "ros"
输出  3
```

[Java 题解与 main](../src/dp/p0072/Solution.java) · [力扣题目](https://leetcode.cn/problems/edit-distance/)
