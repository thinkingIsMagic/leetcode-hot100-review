# 回溯

明确路径代表什么、何时产出、从哪里选下一项，以及递归返回后要恢复哪些状态。

[返回目录](../README.md)

<a name="p0046"></a>
## 46. 全排列 · 中等

- **识别线索**　互异元素的全排列，顺序不同即不同结果。
- **解题思路**　每层填写一个位置，用 used 记录已经选过的下标。路径满长时复制进答案，返回后撤销选择。
- **时间复杂度**　O(n·n!)
- **额外空间复杂度**　O(n)

```text
输入  nums = [1, 2, 3]
输出  [[1, 2, 3], [1, 3, 2], [2, 1, 3], [2, 3, 1], [3, 1, 2], [3, 2, 1]]
```

[Java 题解与 main](../src/backtrack/p0046/Solution.java) · [力扣题目](https://leetcode.cn/problems/permutations/)

<a name="p0078"></a>
## 78. 子集 · 中等

- **识别线索**　枚举互异元素的全部子集，包含空集。
- **解题思路**　每个递归状态都是一个合法子集。下一元素只从当前下标之后选，使每个子集仅以升序下标生成一次。
- **时间复杂度**　O(n·2ⁿ)
- **额外空间复杂度**　O(n)

```text
输入  nums = [1, 2]
输出  [[], [1], [1, 2], [2]]
```

[Java 题解与 main](../src/backtrack/p0078/Solution.java) · [力扣题目](https://leetcode.cn/problems/subsets/)

<a name="p0017"></a>
## 17. 电话号码的字母组合 · 中等

- **识别线索**　每位数字映射到若干字母，要枚举所有拼接组合。
- **解题思路**　递归深度对应数字下标，用字符数组填写该位置。填完一次就构造一个字符串，空输入返回空列表。
- **时间复杂度**　O(n·R)，非空时 R 为组合数，至多 4ⁿ
- **额外空间复杂度**　O(n)

```text
输入  digits = "23"
输出  [ad, ae, af, bd, be, bf, cd, ce, cf]
```

[Java 题解与 main](../src/backtrack/p0017/Solution.java) · [力扣题目](https://leetcode.cn/problems/letter-combinations-of-a-phone-number/)

<a name="p0039"></a>
## 39. 组合总和 · 中等

- **识别线索**　每个候选正数可重复用，找总和等于目标的不同组合。
- **解题思路**　候选排序，从 start 往后选择。下一层仍允许同一下标以支持重复用，只向后选可去除排列重复。值超过剩余量就剪掉后续。
- **时间复杂度**　O(n log n+D·C(n+D,D)) 上界，D = ⌊target/min⌋
- **额外空间复杂度**　O(D+n)，含 JDK 排序可能使用的临时空间

```text
输入  candidates = [2, 3, 6, 7], target = 7
输出  [[2, 2, 3], [7]]
```

[Java 题解与 main](../src/backtrack/p0039/Solution.java) · [力扣题目](https://leetcode.cn/problems/combination-sum/)

<a name="p0022"></a>
## 22. 括号生成 · 中等

- **识别线索**　生成所有 n 对合法括号，任何前缀都不能先闭合。
- **解题思路**　左括号数量少于 n 时可以加左括号，右括号数小于左括号数时才可加右括号。填满 2n 个位置即记录。
- **时间复杂度**　O(n·Cₙ)，Cₙ 为第 n 个卡特兰数
- **额外空间复杂度**　O(n)

```text
输入  n = 3
输出  [((())), (()()), (())(), ()(()), ()()()]
```

[Java 题解与 main](../src/backtrack/p0022/Solution.java) · [力扣题目](https://leetcode.cn/problems/generate-parentheses/)

<a name="p0079"></a>
## 79. 单词搜索 · 中等

- **识别线索**　网格上按四邻拼出单词，同一条路径不能重复用格子。
- **解题思路**　每个格子尝试作为起点。匹配时标为已访问，递归尝试四邻，返回前恢复，即使短路成功也要恢复。
- **时间复杂度**　O(m·n·3ᴸ)，L 为单词长度
- **额外空间复杂度**　O(L)，递归栈

```text
输入  board = ["ABCE", "SFCS", "ADEE"], word = "ABCCED"
输出  true
```

[Java 题解与 main](../src/backtrack/p0079/Solution.java) · [力扣题目](https://leetcode.cn/problems/word-search/)

<a name="p0131"></a>
## 131. 分割回文串 · 中等

- **识别线索**　枚举整段字符串的所有切分，要求每段都是回文。
- **解题思路**　先预处理每个区间是否为回文。从当前起点试所有合法切点，选中区间就递归处理剩余后缀。
- **时间复杂度**　O(n²+n·2ⁿ)
- **额外空间复杂度**　O(n²)，回文表和当前路径

```text
输入  s = "aab"
输出  [[a, a, b], [aa, b]]
```

[Java 题解与 main](../src/backtrack/p0131/Solution.java) · [力扣题目](https://leetcode.cn/problems/palindrome-partitioning/)

<a name="p0051"></a>
## 51. N 皇后 · 困难

- **识别线索**　每行每列各放一枚皇后，且任意两枚不能共对角线。
- **解题思路**　按行放，每一层试未占用的列和两条对角线。用 row−col 和 row+col 两种编号分别标记斜线，回退时释放三种占位。
- **时间复杂度**　O(n·n!+R·n²) 上界，R 为解数
- **额外空间复杂度**　O(n²)，当前棋盘加递归栈

```text
输入  n = 4
输出  [[.Q.., ...Q, Q..., ..Q.], [..Q., Q..., ...Q, .Q..]]
```

[Java 题解与 main](../src/backtrack/p0051/Solution.java) · [力扣题目](https://leetcode.cn/problems/n-queens/)
