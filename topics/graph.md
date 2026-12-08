# 图

网格连通和扩散先确定入队标记，依赖问题维护入度，前缀查询可把字符串组织成 Trie。

[返回目录](../README.md)

<a name="p0200"></a>
## 200. 岛屿数量 · 中等

- **识别线索**　网格中的陆地按上下左右相连，要求数连通块。
- **解题思路**　扫到未访问陆地就新增一座岛，用 BFS 把这一块陆地全部标为水。入队即标记，避免重复入队。
- **时间复杂度**　O(m·n)
- **额外空间复杂度**　O(m·n)，队列最坏上界

```text
输入  grid = ["11000", "11000", "00100", "00011"]
输出  3
```

[Java 题解与 main](../src/graph/p0200/Solution.java) · [力扣题目](https://leetcode.cn/problems/number-of-islands/)

<a name="p0994"></a>
## 994. 腐烂的橘子 · 中等

- **识别线索**　腐烂从多个起点同时向四邻扩散，求波及全部新鲜橘子的时间。
- **解题思路**　把所有腐烂点放进第 0 层，每次 BFS 处理一层并腐烂其新鲜邻居。若队列耗尽仍有新鲜橘子则返回 −1。
- **时间复杂度**　O(m·n)
- **额外空间复杂度**　O(m·n)

```text
输入  grid = [[2, 1, 1], [1, 1, 0], [0, 1, 1]]
输出  4
```

[Java 题解与 main](../src/graph/p0994/Solution.java) · [力扣题目](https://leetcode.cn/problems/rotting-oranges/)

<a name="p0207"></a>
## 207. 课程表 · 中等

- **识别线索**　课程有有向先修关系，问能否修完所有课程。
- **解题思路**　将先修课指向后续课，统计入度。顺序处理所有入度为零的课程并减少后继入度，处理数不足表示存在环。
- **时间复杂度**　O(V+E)
- **额外空间复杂度**　O(V+E)

```text
输入  numCourses = 2, prerequisites = [[1, 0], [0, 1]]
输出  false
```

[Java 题解与 main](../src/graph/p0207/Solution.java) · [力扣题目](https://leetcode.cn/problems/course-schedule/)

<a name="p0208"></a>
## 208. 实现 Trie (前缀树) · 中等

- **识别线索**　动态插入单词，分别判断完整词与前缀是否存在。
- **解题思路**　每个节点的边代表一个字母。插入沿路径补节点并标词尾，查询完整词必须走到词尾标记，前缀只要求路径存在。
- **时间复杂度**　每个操作 O(L)，L 为该次字符串长度
- **额外空间复杂度**　O(26·P)，P 为不同前缀节点数

```text
输入  insert("apple"), search("apple"), search("app"), startsWith("app"), insert("app"), search("app")
输出  [true, false, true, true]
```

[Java 题解与 main](../src/graph/p0208/Trie.java) · [力扣题目](https://leetcode.cn/problems/implement-trie-prefix-tree/)
